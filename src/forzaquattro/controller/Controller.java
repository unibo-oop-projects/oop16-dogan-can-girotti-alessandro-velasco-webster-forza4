package forzaquattro.controller;

import forzaquattro.model.BoardState;
import forzaquattro.model.PlayerPiece;

/**
 * This is the interface of the controller, it can be used by any user interface
 * (textual, graphical...).
 *
 */
public interface Controller {

    /**
     * 
     * @return
     *          The current player
     */
    PlayerPiece getCurrentPlayer();

    /**
     * Communicates a new move to the model.
     * 
     * @param col
     *          the column of the move
     */
    void newMove(int col);

    /**
     * 
     * @return
     *          The game state
     *          - no winner
     *          - red won
     *          - yellow won
     *          - draw
     */
    BoardState getGameState();

}
