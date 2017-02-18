package forzaquattro.model;

/**
 * 
 * 
 *
 */
public class BoardImpl implements Board {

    private char[][] board;
    private int maxRow, maxCol;
    
    public BoardImpl(int row, int col) {
        // TODO Auto-generated method stub
        this.board = new char[row][col];
        this.maxRow = row;
        this.maxCol = col;
    }

    @Override
    public boolean addmove(int col, PlayerPiece piece) {
        // TODO Auto-generated method stub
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
        
    }

    

}
