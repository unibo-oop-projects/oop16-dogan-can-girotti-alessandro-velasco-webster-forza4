package forzaquattro.model;

/*
 * 
 */
public interface Board {

    void create(int row, int col);

    boolean addmove(int col, PlayerPiece piece);

    BoardState boardState();

    int colSize();

    int rowSize();
}