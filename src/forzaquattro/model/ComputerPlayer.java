package forzaquattro.model;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

/**
 * 
 */
public class ComputerPlayer implements Player {

    private Move move;
    private PlayerPiece piece;
    private PlayerPiece opPiece;
    private BoardState pWState;
    private BoardState oWState;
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
        this.pWState = p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
        this.oWState = p == PlayerPiece.RED ? BoardState.YELLOWWON : BoardState.REDWON;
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
        int score = this.getBoardScore(node, this.piece, true);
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
        int score = this.getBoardScore(node, this.opPiece, false);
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

    private int getBoardScore(final Board node, final PlayerPiece pp, final Boolean max) {
        int p = Utility.getColorPieceEquivalentInInt(pp);
        int score = 0;
        BoardState state = node.boardState();
        if (state != BoardState.STILL_PLAYING) {
            if (max && state == this.pWState) {
                score = Integer.MAX_VALUE;
            } else if (!max && state == this.oWState) {
                score = Integer.MIN_VALUE;
            } else {
                score = 0;
            }
        } else {
            score = getScore(node, p) * p;
        }
        return score;
    }

    private int getScore(final Board node, final int p) {
        int score = 0;
        for (int i = 0; i < node.rowSize(); i++) {
            for (int j = 0; j < node.colSize(); j++) {
                if (node.boardCellValue(i, j) == p) {
                    score = verticalScore(node, j, i, p) + horizontalScore(node, j, i, p)
                            + diagonalScore(node, j, i, p);
                }
            }
        }
        return score;
    }
    private int verticalScore(final Board node, final int c, final int r, final int p) {
        int score = 0;
        int j = (node.rowSize() - 1 - r);
        int n = node.numWinPieces();
        if (j >= n) {
            List<Integer> items = IntStream.range(r, r + n)
                           .map(i -> node.boardCellValue(i, c))
                           .boxed().collect(Collectors.toList());
            if (!items.stream().anyMatch(a -> a != p && a != 0)) {
                score = (int) Math.pow(10, IntStream.range(0, n).map(i -> items.get(i)).sum());
            }
        }
        return score;
    }

    private int horizontalScore(final Board node, final int c, final int r, final int p) {
        int score = 0;
        int j = (node.colSize() - 1 - c);
        int n = node.numWinPieces();
        if (j >= n) {
            List<Integer> items = IntStream.range(c, c + n)
                           .map(i -> node.boardCellValue(r, i))
                           .boxed().collect(Collectors.toList());
            if (!items.stream().anyMatch(a -> a != p && a != 0)) {
                score = (int) Math.pow(10, IntStream.range(0, n).map(i -> items.get(i)).sum());
            }
        }
        return score;
    }

    private int diagonalScore(final Board node, final int c, final int r, final int p) {
        int score = 0;
        return Math.abs(score);
    }

    @Override
    public Move makeMove(final int col, final Game current) throws MoveException {
        // not implemented. this method is for human player
        return null;
    }

}
