package forzaquattro.model;

/**
 * 
 * 
 *
 */
public class BoardImpl implements Board {

    private char[][] board;
    
    @Override
    public void create(int row, int col) {
        // TODO Auto-generated method stub
        this.board = new char[row][col];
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
        return 0;
    }

    @Override
    public int rowSize() {
        // TODO Auto-generated method stub
        return 0;
    }

}
