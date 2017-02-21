package forzaquattro.model;

import java.util.List;
import java.util.ArrayList;
import forzaquattro.utils.Utility;;
/**
 * Board Implementation.
 */
public class BoardImpl implements Board {

    private List<List<String>> board;
    private int maxRow;
    private int maxCol;
    private int lastMove;
    private List<Integer> movesHistory;

    /**
     * BoardImpl constructor.
     * @param row - board max row(height).
     * @param col - board max column(width).
     */
    public BoardImpl(final int row, final int col) {
        // TODO Auto-generated method stub
        this.maxRow = row;
        this.maxCol = col;
        this.movesHistory = new ArrayList<Integer>();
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
    public boolean addmove(final int col, final PlayerPiece piece) {
        // TODO Auto-generated method stub
        for (int i = 0; i < this.maxRow; i++) {
            List<String> subList = this.board.get(i);
            if (subList.get(col) == "-") {
                subList.set(col, Utility.getColorPieceEquivalentInChar(piece));
                return true;
            }
        }
        return false;
    }

    @Override
    public BoardState boardState() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int colSize() {
        // TODO Auto-generated method stub
        return this.maxCol;
    }

    @Override
    public int rowSize() {
        // TODO Auto-generated method stub
        return this.maxRow;
    }

    @Override
    public void reset() {
        // TODO Auto-generated method stub
        for (int i = 0; i < this.maxRow; i++) {
            List<String> subList = this.board.get(i);
            for (int j = 0; j < this.maxCol; j++) {
                subList.set(j, "-");
            }
        }
    }

    @Override
    public int getLastMove() {
        // TODO Auto-generated method stub
        return this.lastMove;
    }

    @Override
    public int moveCount() {
        // TODO Auto-generated method stub
        return this.movesHistory.size();
    }

    @Override
    public List<Integer> getMovesMade() {
        // TODO Auto-generated method stub
        return this.movesHistory;
    }

}
