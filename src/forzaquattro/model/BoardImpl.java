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

    private List<Move> movesHistory;
    private List<Move> winPos;

    private GameVariant variant;
    private PlayerPiece firstMove;
    private int extraMoveOpponent = 0;
    private BoardState lastWinner;
    private int winningPoints;

    /**
     * BoardImpl constructor. 
     * @param game - define what rules to use base on game variant.
     */
    public BoardImpl(final GameVariant game) {
        this.variant = game;
        this.setBoardSize();
    }

    /**
     * set board size base on game variant.
     */
    //CHECKSTYLE:OFF: checkstyle:magicnumber
    private void setBoardSize() {
        this.winningPoints = 4;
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
            this.winningPoints = 5;
        }
        this.lastWinner = null;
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
        this.movesHistory = new ArrayList<Move>();
        this.winPos = new ArrayList<Move>();
    }

    @Override
    public BoardState boardState() {
        BoardState state = checkWinner();
        if (variant == GameVariant.Viviani) {
            if (this.extraMoveOpponent == 0) {
                if (state != BoardState.STILL_PLAYING && state != this.lastWinner &&
                                state != BoardState.DRAW) {
                    state = BoardState.DRAW;
                } else {
                    state = this.lastWinner;
                }
            } else {
                this.extraMoveOpponent = 0;
                if ((this.firstMove == PlayerPiece.RED && state == BoardState.REDWON) ||
                                (this.firstMove == PlayerPiece.YELLOW &&
                                state == BoardState.YELLOWWON)) {
                    this.lastWinner = state;
                    state = BoardState.STILL_PLAYING;
                }
            }
        }
        return state;
    }
    
    private BoardState checkWinner() {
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
        this.setBoardSize();
    }

    @Override
    public Move getLastMove() {
        if (this.movesHistory.size() > 0) {
            return this.movesHistory.get(0);
        }
        return null;
    }

    @Override
    public int moveCount() {
        return this.movesHistory.size();
    }

    @Override
    public List<Move> getMovesMade() {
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
        BoardState state = BoardState.STILL_PLAYING;
        int j = (this.maxCol - col);
        int c = col;
        int v = this.boardCellValue(row, col);
        int count;
        // from left to right;
        if (j >= this.winningPoints) {
            count = IntStream.range(col, col + this.winningPoints)
                            .map(i -> this.board.get(row).get(i))
                            .sum();
            if (Math.abs(count) == this.winningPoints) {
                // save winning positions.
                for (int ii = 0; ii < this.winningPoints; ii++) {
                    this.winPos.add(new Move(row, c, v));
                    c++;
                }
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                state = (p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON);
                if (this.variant == GameVariant.Viviani) {
                    state = this.vivianiCheck(state);
                }
            }
        }
        return state;
    }

    /**
     * @return
     */
    private BoardState checkVertical(final int row, final int col) {
        BoardState state = BoardState.STILL_PLAYING;
        int j = (this.maxRow - row);
        int count;
        int r = row;
        int v = this.boardCellValue(row, col);
        if (j >= this.winningPoints) {
            count = IntStream.range(row, row + this.winningPoints)
                           .map(i -> this.board.get(i).get(col))
                           .sum();
            if (Math.abs(count) == this.winningPoints) {
                // save winning positions.
                for (int ii = 0; ii < this.winningPoints; ii++) {
                    this.winPos.add(new Move(r, col, v));
                    r++;
                }
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                state = (p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON);
                if (this.variant == GameVariant.Viviani) {
                    state = this.vivianiCheck(state);
                }
            }
        }
        return state;
    }

    /**
     * @return
     */
    private BoardState checkDiagonal(final int row, final int col) {
        BoardState state = BoardState.STILL_PLAYING;
        int count = 0;
        int r = (this.maxRow - row);
        int c = (this.maxCol - col);
        int v = this.boardCellValue(row, col);
        // diagonal forward
        if (r >= this.winningPoints && c >= this.winningPoints) {
            c = col;
            for (r = row; r < this.winningPoints; r++) {
                this.winPos.add(new Move(r, c, v));
                count += this.board.get(r).get(c);
                c++;
            }

            if (Math.abs(count) == this.winningPoints) {
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                state = (p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON);
                if (this.variant == GameVariant.Viviani) {
                    state = this.vivianiCheck(state);
                }
            } else {
                this.winPos.clear();
            }
        }
        
        if (r >= this.winningPoints && col >= (this.winningPoints -1) && state == BoardState.STILL_PLAYING) {
            c = col;
            count = 0;
            for (r = row; r < this.winningPoints; r++) {
                this.winPos.add(new Move(r, c, v));
                count += this.board.get(r).get(c);
                c--;
            }
            if (Math.abs(count) == this.winningPoints) {
                PlayerPiece p = Utility.convertCountToPlayerPiece(count);
                state = (p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON);
                if (this.variant == GameVariant.Viviani) {
                    state = this.vivianiCheck(state);
                }
            } else {
                this.winPos.clear();
            }
        }
        return state;
    }

    private BoardState vivianiCheck(final BoardState p) {
        if (this.lastWinner != null && p == this.lastWinner) {
            return BoardState.STILL_PLAYING;
        }
        return p;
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
        String p;
        Boolean pr = false;
        for (int k = 0; k < this.maxCol; k++) {
            System.out.print("[" + k + "]");
        }
        System.out.println();
        for (int i = this.maxRow - 1; i >= 0; i--) {
            for (int j = 0; j < this.maxCol; j++) {
                p = Utility.intPlayerPieceToString(this.board.get(i).get(j));
                if (this.winPos.size() > 0) {
                    for (int k = 0, l = this.winPos.size(); k < l; k++) {
                        Move pos = this.winPos.get(k);
                        if (pos.getColIndex() == j && pos.getRowIndex() == i) {
                            System.out.print("[W]");
                            pr = true;
                        }
                    }
                }
                if (!pr) {
                    System.out.print("[" + p + "]");
                }
                pr = false;
            }
            System.out.println("[" + i + "]");
        }
    }

    @Override
    public List<Move> winningPositions() {
        return this.winPos;
    }

    @Override
    public Move droppiece(int col, PlayerPiece piece) throws MoveException {
        if (this.lastPiece() == piece) {
            throw new MoveException("Un giocatore non puo' giocare 2 volte di seguito!");
        }
        if (col < 0 || col >= this.maxCol) {
            throw new MoveException("Colonna non valida! Impostare colonna con valore tra 0 e " + (this.maxCol - 1));
        }

        for (int i = 0; i < this.maxRow; i++) {
            List<Integer> subList = this.board.get(i);
            if (subList.get(col) == 0) {
                int p = Utility.getColorPieceEquivalentInInt(piece);
                Move m = new Move(i, col, p);
                subList.set(col, p);
                // save first move if variant is viviani.
                if (this.firstMove == null && this.variant == GameVariant.Viviani) {
                    this.firstMove = piece;
                }
                
                this.movesHistory.add(0, m);
                return m;
            }
        }
        throw new MoveException("Colonna piena!");
    }

    @Override
    public Board clone() {
        BoardImpl clone = new BoardImpl(this.variant);
        
        clone.firstMove = this.firstMove;
        // copy board
        for (int i = 0; i < clone.maxRow; i++) {
            for (int j = 0; j < clone.maxCol; j++) {
                clone.board.get(i).set(j, this.boardCellValue(i, j));
            }
        }
        this.movesHistory.stream().forEach(o -> 
                clone.movesHistory.add(new Move(o.getRowIndex(), o.getColIndex(), o.getValue())));
        this.winPos.stream().forEach(o -> 
                clone.winPos.add(new Move(o.getRowIndex(), o.getColIndex(), o.getValue())));
        clone.extraMoveOpponent = this.extraMoveOpponent;
       
        return clone;
    }
    
    @Override
    public int numWinPieces() {
        return this.winningPoints;
    }
    
    @Override
    public int boardCellValue(final int r, final int c) {
        return this.board.get(r).get(c);
    }

    @Override
    public void undoLastMove() {
        Move m = this.getLastMove();
        if (m != null) {
            this.board.get(m.getRowIndex()).set(m.getColIndex(), 0);
            this.movesHistory.remove(0);
        }
    }
    
    private PlayerPiece lastPiece() {
        if (this.movesHistory.size() > 0) {
            return Utility.convertCountToPlayerPiece(this.movesHistory.get(0).getValue());
        }
        return null;
    }
}
