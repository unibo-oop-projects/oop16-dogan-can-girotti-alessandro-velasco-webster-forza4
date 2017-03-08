package forzaquattro.model;

import java.util.ArrayList;
import java.util.List;
import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

/**
 * 
 */
public class ComputerPlayer implements Player {

    private Move move;
    private PlayerPiece piece;
    private PlayerPiece opPiece;
    private int aiLevel;
    private Board board;

    /**
     * 
     * @param p - Computer Piece.
     * @param compLevel - define how strong the computer level is.
     */
    public ComputerPlayer(final PlayerPiece p, final int compLevel) {
        this.piece = p;
        this.aiLevel = compLevel;
        this.opPiece = Utility.getOpponentPiece(p);
    }

    @Override
    public PlayerType getType() {
        return PlayerType.COMPUTER;
    }

    @Override
    public PlayerPiece getPlayerColorPiece() {
        return this.piece;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "Computer [c=" + this.piece + ", nextMoveCol=" + this.move + "]";
    }

    @Override
    public String playerName() {
        // TODO Auto-generated method stub
        return " Computer (AI) ";
    }

    @Override
    public Move makeMove(final Game current) throws MoveException {
        if (current == null) {
            throw new IllegalArgumentException("currentGame " + null);
        }
        this.board = (Board) current.getCurrentBoard().clone();
        generateMove();
        return current.addpiece(this.move.getColIndex(), this.piece);
    }

    private Boolean finished(final Board node) {
        if (node.boardState() != BoardState.STILL_PLAYING) {
            return true;
        }
        return false;
    }

    /**
     * this method will generate computer possible move
     */
    private void generateMove() {
        int[] best = this.maximize(this.board, this.aiLevel, Integer.MIN_VALUE + 100, Integer.MAX_VALUE - 100);
        this.move = new Move(0, best[0]);
    }

    private int[] maximize(final Board node, final int depth, final int alpha, final int beta) {
        int score = this.score(node);
        int a = alpha;
        int[] max = { -1, alpha };

        if (depth == 0 || finished(node)) {
            return new int [] {-1, score };
        }

        for (int column = 0; column < node.colSize(); column++) {
            Board newBoard = (Board) node.clone();
            try {
                newBoard.droppiece(column, this.piece);

                int[] next = minimize(newBoard, depth - 1, a, beta);
                if (max[0] == -1 || next[1] > max[1]) {
                    max[0] = column;
                    max[1] = next[1];
                    a = next[1];
                }
                if (a >= beta) {
                    return max;
                }
            } catch (MoveException e) {
                e.printStackTrace();
            }

        }
        return max;
    }

    private int[] minimize(final Board node, final int depth, final int alpha, final int beta) {
        int score = this.score(node);
        int[] min = { -1, beta };
        int b = beta;
        if (depth == 0 || finished(node)) {
            return new int [] {-1, score };
        }

        for (int column = 0; column < node.colSize(); column++) {
            Board newBoard = (Board) node.clone();
            try {
                newBoard.droppiece(column, this.opPiece);
                int[] next = maximize(newBoard, depth - 1, alpha, b);
                if (min[0] == -1 || next[1] < min[1]) {
                    min[0] = column;
                    min[1] = next[1];
                    b = next[1];
                }
                if (alpha >= b) {
                    return min;
                }
            } catch (MoveException e) {
                e.printStackTrace();
            }
        }
        return min;
    }

    private int scorePosition(final Board node, final int row, final int col, final int deltaR, final int deltaC) {
        int playerPoints = 0;
        int opponentPoints = 0;
        int r = row;
        int c = col;
        int p = Utility.getColorPieceEquivalentInInt(this.piece);
        int o = p == 1 ? -1 : 1;
        List<Integer> playerWinningPieces = new ArrayList<Integer>();
        List<Integer> opponentWinningPieces = new ArrayList<Integer>();
        int maxPoints = node.numWinPieces();

        for (int i = 0; i < maxPoints; i++) {
            int v = node.boardCellValue(r, c);
            if (v == p) {
                playerPoints++;
                playerWinningPieces.add(v);
            } else if (v == o) {
                opponentPoints++;
                opponentWinningPieces.add(v);
            }
            r += deltaR;
            c += deltaC;
        }
        if (playerPoints == maxPoints) {
          return Integer.MAX_VALUE;
        } else if (opponentPoints == maxPoints) {
            return Integer.MIN_VALUE;
        }
        return playerPoints;
    }

    private int score(final Board node) {
        int verticalpoints = 0;
        int horizontalpoints = 0;
        int diagonalpoints1 = 0;
        int diagonalpoints2 = 0;
        int maxRow = node.rowSize();
        int maxCol = node.colSize();
        int mPieces = node.numWinPieces() - 1;
        // Possible situations
        //  0  1  2  3  4  5  6
        // [x][ ][ ][ ][ ][ ][ ] 0
        // [x][x][ ][ ][ ][ ][ ] 1
        // [x][x][x][ ][ ][ ][ ] 2
        // [x][x][x][ ][ ][ ][ ] 3
        // [ ][x][x][ ][ ][ ][ ] 4
        // [ ][ ][x][ ][ ][ ][ ] 5
        for (int row = 0; row < (maxRow - mPieces); row++) {
            for (int column = 0; column < maxCol; column++) {
                int score = this.scorePosition(node, row, column, 1, 0);
                if (Math.abs(score) == Integer.MAX_VALUE) {
                    return score;
                }
                verticalpoints += score;
            }
        }
        // Possible situations
        //  0  1  2  3  4  5  6
        // [x][x][x][x][ ][ ][ ] 0
        // [ ][x][x][x][x][ ][ ] 1
        // [ ][ ][x][x][x][x][ ] 2
        // [ ][ ][ ][x][x][x][x] 3
        // [ ][ ][ ][ ][ ][ ][ ] 4
        // [ ][ ][ ][ ][ ][ ][ ] 5
        for (int row = 0; row < maxRow; row++) {
            for (int column = 0; column < (maxCol - mPieces); column++) {
                int score = this.scorePosition(node, row, column, 1, 1);
                if (Math.abs(score) == Integer.MAX_VALUE) {
                    return score;
                }
                horizontalpoints += score;
            }
        }
        //  0  1  2  3  4  5  6
        // [x][ ][ ][ ][ ][ ][ ] 0
        // [ ][x][ ][ ][ ][ ][ ] 1
        // [ ][ ][x][ ][ ][ ][ ] 2
        // [ ][ ][ ][x][ ][ ][ ] 3
        // [ ][ ][ ][ ][ ][ ][ ] 4
        // [ ][ ][ ][ ][ ][ ][ ] 5
        for (int row = 0; row < maxRow; row++) {
            for (int column = 0; column <= (maxCol - mPieces + 1); column++) {
                int score = this.scorePosition(node, row, column, -1, 1);
                if (Math.abs(score) == Integer.MAX_VALUE) {
                    return score;
                }
                diagonalpoints1 += score;
            }
        }
        // Possible situation
        //  0  1  2  3  4  5  6
        // [ ][ ][ ][x][ ][ ][ ] 0
        // [ ][ ][x][ ][ ][ ][ ] 1
        // [ ][x][ ][ ][ ][ ][ ] 2
        // [x][ ][ ][ ][ ][ ][ ] 3
        // [ ][ ][ ][ ][ ][ ][ ] 4
        // [ ][ ][ ][ ][ ][ ][ ] 5
        for (int row = 0; row < (maxRow - mPieces); row++) {
            for (int column = 0; column < (maxCol - mPieces); column++) {
                int score = this.scorePosition(node, row, column, 1, 1);
                if (Math.abs(score) == Integer.MAX_VALUE) {
                    return score;
                }
                diagonalpoints1 += score;
            }
        }
        return horizontalpoints + verticalpoints + diagonalpoints1 + diagonalpoints2;
    }
    @Override
    public Move makeMove(final int col, final Game current) throws MoveException {
        // not implemented. this method is for human player
        return null;
    }

}
