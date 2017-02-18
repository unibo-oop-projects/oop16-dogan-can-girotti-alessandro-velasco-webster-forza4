package forza4.controller;

import forza4.model.*;

public interface Controller {

    PlayerPiece getCurrentPlayer();

    void newMove(int col);

    boolean checkWon(PlayerPiece p);

}
