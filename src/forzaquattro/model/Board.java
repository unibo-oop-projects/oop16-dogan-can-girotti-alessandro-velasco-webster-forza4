package forzaquattro.model;

/*
 * 
 */
public interface Board {

    void create(int r, int c);

    boolean addmove(int c);

    BoardState boardState();

    int colSize();

    int rowSize();
}