package forzaquattro.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;

import forzaquattro.utils.Utility;
import forzaquattro.utils.MoveException;

/**
 * Board Implementation.
 */
public class BoardImpl implements Board {

    private List<List<String>> board;
    private int maxRow;
    private int maxCol;
    private int lastMove;
    private List<Integer> movesHistory;
    private PlayerPiece pp;

    /**
     * BoardImpl constructor.
     * @param row - board max row(height).
     * @param col - board max column(width).
     */
    public BoardImpl(final int row, final int col) {
        this.maxRow = row;
        this.maxCol = col;
        this.movesHistory = new ArrayList<Integer>();
        this.lastMove = -1;
        createBoard();
    }

    private void createBoard() {
        this.board = new ArrayList<List<String>>(this.maxRow);
        for (int i = 0; i < this.maxRow; i++) {
            List<String> subList = new ArrayList<String>(this.maxCol);
            for (int j = 0; j < this.maxCol; j++) {
                subList.add("-");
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
            List<String> subList = this.board.get(i);
            if (subList.get(col) == "-") {
                subList.set(col, Utility.getColorPieceEquivalentInChar(piece));
                this.lastMove = col;
                pp = piece;
                return i;
            }
        }
        throw new MoveException("Colonna piena!");
    }

    @Override
    public BoardState boardState() {
        for (int i = 0; i < this.maxRow; i++) {
            for (int j = 0; j < this.maxCol; j++) {
                List<String> s = this.board.get(i);
                String p = s.get(j);
                BoardState state = this.checkHorizontal(p, i, j);
                if (state != BoardState.STILL_PLAYING) {
                    return state;
                }
                state = this.checkVertical(p, i, j);
                if (state != BoardState.STILL_PLAYING) {
                    return state;
                }
                state = this.checkDiagonal(p, i, j);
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
            List<String> subList = this.board.get(i);
            for (int j = 0; j < this.maxCol; j++) {
                subList.set(j, "-");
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
     * 
     * @return
     */
    private BoardState checkHorizontal(final String currpiece, final int row, final int col) {
        int count = 0;
        int j = col;
        // from left to right;
        while (j < this.maxCol && this.board.get(row).get(j) == currpiece && count < 4) {
            count++;
            j++;
        }
        j = col;
        count = 0;
        while (j >= 0 && this.board.get(row).get(j) == currpiece && count < 4) {
            j--;
            count++;
        }

        if (count == 4) {
            //
            PlayerPiece p = Utility.convertCharIntoPlayerPiece(currpiece);
            return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
        }
        return BoardState.STILL_PLAYING;
    }

    /**
     * 
     * @return
     */
    private BoardState checkVertical(final String currpiece, final int row, final int col) {
        int count = 0;
        int j = row;
        // from down -> up;
        while (j < this.maxRow && (this.board.get(j)).get(col) == currpiece && count < 4) {
            System.out.print(this.board.get(j).get(col));
            count++;
            j++;
        }
        System.out.println();
        j = row;
        // from up -> down
        while (j >= 0 && this.board.get(j).get(col) == currpiece && count < 4) {
            System.out.print(this.board.get(j).get(col));
            j--;
            count++;
        }
        if (count == 4) {
            this.drawBoard();
            PlayerPiece p = Utility.convertCharIntoPlayerPiece(currpiece);
            return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
        }
        System.out.println();
        return BoardState.STILL_PLAYING;
    }

    /**
     * 
     * @return
     */
    private BoardState checkDiagonal(final String currpiece, final int row, final int col) {
        int countB = 0;
        int countF = 0;
        int j = col;
        int i = row;
        // go downward forward
        while (i < this.maxRow && j < this.maxCol && this.board.get(i).get(j) == currpiece
                && countB < 4) {
            countB++;
            i++;
            j++;
        }
        i = row;
        j = col;
        // go upward backward
        while (i > 0 && j > 0 && this.board.get(i).get(j) == currpiece
                && countB < 4) {
            countB++;
            i--;
            j--;
        }
        i = row;
        j = col;
        // go upward forward
        while (i > 0 && j < this.maxCol - 1 && this.board.get(i).get(j) == currpiece
                && countF < 4) {
            countF++;
            i--;
            j++;
        }
        i = row;
        j = col;
        // go downward backward
        while (i < this.maxRow && j >= 0 && this.board.get(i).get(j) == currpiece
                && countB < 4) {
            countB++;
            i++;
            j--;
        }
        if (countB == 4 || countF == 4) {
            //
            PlayerPiece p = Utility.convertCharIntoPlayerPiece(currpiece);
            return p == PlayerPiece.RED ? BoardState.REDWON : BoardState.YELLOWWON;
        }
        return BoardState.STILL_PLAYING; 
    }

    @Override
    public Boolean isEmpty() {
        Boolean empty = true;
        for (Iterator<List<String>> i = this.board.iterator(); i.hasNext();) {
            List<String> item = i.next();
            empty = !item.stream().anyMatch(c -> c != "-");
            if (!empty) {
                break;
            }
        }
        return empty;
    }

    @Override
    public void drawBoard() {
        for (int i = this.maxRow - 1; i >= 0; i--) {
            List<String> item = this.board.get(i);
            item.forEach(c -> System.out.print(c));
            System.out.println();
        }
    }
}
