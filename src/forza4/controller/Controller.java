package forza4.controller;


public interface Controller {

    Player getCurrentPlayer();

    void newMove(int col);

    boolean checkWon(Player p);
    
}
