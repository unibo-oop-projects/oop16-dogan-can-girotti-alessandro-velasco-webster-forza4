package forzaquattro.model;

/**
 * Object to indicate where Piece is set.
 */
public class PiecePos {
    /**
     * Piece row index position.
     */
    private int row;
    /**
     * Piece col index position.
     */
    private int col;
    /**
     * 
     * @param r - row index where Piece is set.
     * @param c - col index where piece is set.
     */
    public PiecePos(final int r, final int c) {
        this.row = r;
        this.col = c;
    }

    /**
     * @return - row index where piece is set.
     */
    public int getRowIndex() {
        return this.row;
    }

    /**
     * @return - column index where piece is set.
     */
    public int getColIndex() {
        return this.col;
    }
}
