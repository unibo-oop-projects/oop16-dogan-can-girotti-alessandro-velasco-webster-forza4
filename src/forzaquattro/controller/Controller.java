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
     * Method called by the View to set the Settings.
     * @param variant
     *                  Forza4 or Forza5
     * @param p
     *                  Player vs Player or Player vs Computer
     * @param d
     *                  Difficult (Easy, Medium, Hard)
     */
    void setSettings(int variant, PlayerSetting p, Difficult d);
    /**
     * 
     * @return
     *          The current player
     */
    PlayerPiece getCurrentPlayer();

    /**
     * Called by the view.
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

    /**
     * Settings for Player vs Player, Player vs Computer.
     *
     */
    enum PlayerSetting {
        PvP,
        PvC
    }

    /**
     * Settings for the Difficult.
     *
     */
    enum Difficult {
        EASY,
        MEDIUM,
        HARD
    }

}
