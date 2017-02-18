package forzaquattro.model;

/*
 * 
 */
public interface Board {

    boolean addmove(int col, PlayerPiece piece);

    BoardState boardState();

    int colSize();

    int rowSize();
    
    void reset();
}