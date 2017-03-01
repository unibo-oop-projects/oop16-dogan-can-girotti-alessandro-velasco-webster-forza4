package forzaquattro.model;

import java.util.List;
import java.util.stream.IntStream;
import java.util.ArrayList;
import java.util.Iterator;

import forzaquattro.utils.Utility;
import forzaquattro.utils.MoveException;

/**
 * Board Implementation.
 */
public class BoardImpl implements Board {

    private List<List<Integer>> board;
    private int maxRow;
    private int maxCol;
    private int lastMove;

    private List<Integer> movesHistory;
    private PlayerPiece pp;
    private List<PiecePos> winPos;

    private GameVariant variant;
    private PlayerPiece firstMove;
    private int extraMoveOpponent = 0;

    /**
     * BoardImpl constructor. 
     * @param game - define what rules to use base on game variant.
     */
    public BoardImpl(final GameVariant game) {
        this.variant = game;
        this.setBoardSize();
    }

    /**
     * BoardImpl constructor.
     * @param row - board max row(height).
     * @param col - board max column(width).
     * @deprecated - to be removed.
     */
    public BoardImpl(final int row, final int col) {
        this.maxRow = row;
        this.maxCol = col;
        this.movesHistory = new ArrayList<Integer>();
        this.lastMove = -1;
        this.winPos = new ArrayList<PiecePos>(4);
        createBoard();
    }

    /**
     * set board size base on game variant.
     */
    //CHECKSTYLE:OFF: checkstyle:magicnumber
    private void setBoardSize() {
        if (this.variant == GameVariant.Viviani) {
            this.maxCol = 8;
            this.maxRow = 8;
            this.extraMoveOpponent = 1;
        } else if (this.variant == GameVariant.C4 || this.variant == GameVariant.Attenta) {
            this.maxCol = 7;
            this.maxRow = 6;
        } else if (this.variant == GameVariant.C5) {
            this.maxRow = 7;
            this.maxCol = 9;
        }
        this.createBoard();
    }

    /**
     * create board array and setting 0 to each cell.
     */
    private void createBoard() {
        this.board = new ArrayList<List<Integer>>(this.maxRow);
        for (int i = 0; i < this.maxRow; i++) { 
            List<Integer> subList = new ArrayList<Integer>(this.maxCol);
            for (int j = 0; j < this.maxCol; j++) {
                subList.add(0);
            }
            this.board.add(subList);
        }
    }

    @Override
    public int addmove(final int col, final PlayerPiece piece) throws MoveException {
        if (pp == piece) {
            throw new MoveException("Un giocatore non puo' giocare 2 volte di seguito!");
        }
        if (col < 0 || col >= this.maxCol) {
            throw new MoveException("Colonna non valida! Impostare colonna con valore tra 0 e " + (this.maxCol - 1));
        }

        for (int i = 0; i < this.maxRow; i++) {
            List<Integer> subList = this.board.get(i);
            if (subList.get(col) == 0) {
                subList.set(col, Utility.getColorPieceEquivalentInInt(piece));
                this.lastMove = col;
                pp = piece;
                // save first move if variant is viviani.
                if (this.firstMove == null && this.variant == GameVariant.Viviani) {
                    this.firstMove = piece;
                }
                return i;
            }
        }
        throw new MoveException("Colonna piena!");
    }

    @Override
    public BoardState boardState() {
        for (int i = 0; i < this.maxRow; i++) {
            for (int j = 0; j < this.maxCol; j++) {
                BoardState state = this.checkHorizontal(i, j);
                if (state != BoardState.STILL_PLAYING) {
                    return state;
                }
                state = this.checkVertical(i, j);
                if (state != BoardState.STILL_PLAYING) {
                    return state;
                }
                state = this.checkDiagonal(i, j);
                if (state != BoardState.STILL_PLAYING) {
                    return state;
                }
            }
        }
        if (this.isFull()) {
            return BoardState.DRAW;
        }
        return BoardState.STILL_PLAYING;
    }

    @Override
    public int colSize() {
        return this.maxCol;
    }

    @Override
    public int rowSize() {
        return this.maxRow;
    }

    @Override
    public void reset() {
        for (int i = 0; i < this.maxRow; i++) {
            List<Integer> subList = this.board.get(i);
            for (int j = 0; j < this.maxCol; j++) {
                subList.set(j, 0);
            }
        }
        this.movesHistory.clear();
        this.lastMove = -1;
    }

    @Override
    public int getLastMove() {
        return this.lastMove;
    }

    @Override
    public int moveCount() {
        return this.movesHistory.size();
    }

    @Override
    public List<Integer> getMovesMade() {
        return this.movesHistory;
    }

    @Override
    public Boolean isFull() {
        return this.maxCol * this.maxRow == this.moveCount();
    }

    /**
     * @return
     */
    private BoardState checkHorizontal(final int row, final int col) {
        int j = (this.maxCol - 1 - col);
        int c = col;
        int count;
        // from left to right;
        if (j >= 4) {
            count = IntStream.range(col, col + 4)
                            .map(i -> this.board.get(row).get(i))
                            .sum();
            if (Math.abs(count) == 4) {
                // save winning positions.
                for (int ii = 0; ii < 4; ii++) {
                    this.winPos.add(new PiecePos(row, c));
                    c++;
                }
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
            }
        }
        return BoardState.STILL_PLAYING;
    }

    /**
     * @return
     */
    private BoardState checkVertical(final int row, final int col) {
        int j = (this.maxRow - 1 - row);
        int count;
        int r = row;
        if (j >= 4) {
            count = IntStream.range(row, row + 4)
                           .map(i -> this.board.get(i).get(col))
                           .sum();
            if (Math.abs(count) == 4) {
                // save winning positions.
                for (int ii = 0; ii < 4; ii++) {
                    this.winPos.add(new PiecePos(r, col));
                    r++;
                }
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
            }
        }
        return BoardState.STILL_PLAYING;
    }

    /**
     * @return
     */
    private BoardState checkDiagonal(final int row, final int col) {
        int count = 0;
        int j = (this.maxCol - 1 - col);
        int i = (this.maxRow - 1 - row);
        // diagonal forward
        if (j >= 4 && i >= 4) {
            count = IntStream.range(row, row + 4)
                            .map(r -> this.board.get(r).get(r))
                            .sum();
            if (Math.abs(count) == 4) {
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
            }
        }
        if (i >= 4 && col >= 4) {
            count = IntStream.range(row, row + 4)
                            .map(r -> this.board.get(r).get((row + 4) - r - 1))
                            .sum();
            if (Math.abs(count) == 4) {
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
            }
        }
        return BoardState.STILL_PLAYING; 
    }

    @Override
    public Boolean isEmpty() {
        Boolean empty = true;
        for (Iterator<List<Integer>> i = this.board.iterator(); i.hasNext();) {
            List<Integer> item = i.next();
            empty = !item.stream().anyMatch(c -> c != 0);
            if (!empty) {
                break;
            }
        }
        return empty;
    }

    @Override
    public void drawBoard() {
        for (int i = this.maxRow - 1; i >= 0; i--) {
            List<Integer> item = this.board.get(i);
            item.forEach(c -> System.out.print(Utility.intPlayerPieceToString(c)));
            System.out.println();
        }
        System.out.println("-------------");
    }

    @Override
    public List<PiecePos> winningPositions() {
        return this.winPos;
    }

    @Override
    public PiecePos droppiece(int col, PlayerPiece piece) throws MoveException {
        if (pp == piece) {
            throw new MoveException("Un giocatore non puo' giocare 2 volte di seguito!");
        }
        if (col < 0 || col >= this.maxCol) {
            throw new MoveException("Colonna non valida! Impostare colonna con valore tra 0 e " + (this.maxCol - 1));
        }

        for (int i = 0; i < this.maxRow; i++) {
            List<Integer> subList = this.board.get(i);
            if (subList.get(col) == 0) {
                subList.set(col, Utility.getColorPieceEquivalentInInt(piece));
                this.lastMove = col;
                pp = piece;
                // save first move if variant is viviani.
                if (this.firstMove == null && this.variant == GameVariant.Viviani) {
                    this.firstMove = piece;
                }
                return new PiecePos(i, col);
            }
        }
        throw new MoveException("Colonna piena!");
    }
}
