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
    private BoardState pWState;
    private BoardState oWState;
    private int aiLevel;
    private Board board;
    private Boolean win;
    private Boolean opWin;
    private Boolean validMove;

    /**
     * 
     * @param piece - Computer Piece.
     * @param compLevel - define how strong the computer level is.
     */
    public ComputerPlayer(final PlayerPiece piece, final int compLevel) {
        this.piece = piece;
        this.aiLevel = compLevel;
        this.pWState = piece == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
        this.oWState = piece == PlayerPiece.RED ? BoardState.YELLOWWON : BoardState.REDWON;
    }

    @Override
    public PlayerType getType() {
        // TODO Auto-generated method stub
        return PlayerType.COMPUTER;
    }

    @Override
    public PlayerPiece getPlayerColorPiece() {
        // TODO Auto-generated method stub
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

    /**
     * this method will generate computer possible move
     */
    private void generateMove() {
        this.alphabeta(this.board, this.aiLevel, Integer.MIN_VALUE, Integer.MAX_VALUE, true);
    }
    private Boolean validateMove(final Board node, final int col, final PlayerPiece p) {
        try {
            this.move = node.droppiece(col, p);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            return false;
        }
        return true;
    }

    private int alphabeta(final Board node, final int depth, final int alpha, final int beta, final Boolean maxPlayer) {
        int best = 0;
        Move bestMove;
        if (depth == 0 || node.boardState() != BoardState.STILL_PLAYING) {
            return getBoardScore(node);
        } else if (maxPlayer) {
            best = alpha;

            for (int i = 0; i < node.colSize(); i++) {
                if (validateMove(node, i, this.piece)) {
                    bestMove = this.move; // save move;
                    int score = alphabeta(node, depth - 1, best, beta, false);
                    best = Math.max(best, score);
                    if (beta <= best) {
                        this.move = bestMove;
                        break;
                    }
                }
            }
        } else {
            best = beta;

            for (int i = 0; i < node.colSize(); i++) {
                if (validateMove(node, i, Utility.getOpponentPiece(this.piece))) {
                    int score = alphabeta(node, depth - 1, best, beta, true);
                    best = Math.max(best, score);
                    if (best <= alpha) {
                        break;
                    }
                }
            }
        }
        return best;
    }

    private int getBoardScore(final Board node) {
        int p = Utility.getColorPieceEquivalentInInt(this.piece);
        int o = p == 1 ? -1 : 1;
        int score = 0;
        BoardState state = node.boardState();
        if (state == this.pWState) {
            score = Integer.MAX_VALUE;
        } else if (state == this.pWState) {
            score = Integer.MIN_VALUE;
        } else {
            score += getScore(node, p);
            score -= getScore(node, o);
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
