package forzaquattro.controller;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

import forzaquattro.model.Board;
import forzaquattro.model.BoardState;
import forzaquattro.model.Game;
import forzaquattro.model.GameType;
import forzaquattro.model.PlayerPiece;
import forzaquattro.view.View;

/**
 * Implements the Controller interface.
 * 
 * The Controller of the application takes care of the communication between view and model.
 * 
 *
 */
public class ControllerImpl implements Controller {

    private Game model = null;
    private PlayerPiece currentPlayer = PlayerPiece.RED;    // Player1 starts the game and is always red
    private final Collection<View> views = Collections.synchronizedCollection(new LinkedList<>());


    /**
     * The constructor of the Controller.
     *          The Model passed as argument
     */
    public ControllerImpl() {

    }

    @Override
    public void setSettings(final int variant, final GameType gt, final Difficult d) {
        switch(variant) {
            case 4:
                    this.model = new Game(6, 7, gt);
                    this.views.forEach(e -> e.drawTable(6, 7));
                 break;
            case 5:
                this.model = new Game(7, 9, gt);
            default:
        }
    }

    @Override
    public PlayerPiece getCurrentPlayer() {
//      return this.model.getCurrentPlayer();
        return null;
    }

    @Override
    public void newMove(final int col) {

        if (this.model.setMove(col, this.getCurrentPlayer())) {
            this.currentPlayer = this.currentPlayer == PlayerPiece.RED ? PlayerPiece.YELLOW : PlayerPiece.RED;
            this.views.forEach(e -> e.drawMove(col));
        }
    }

    @Override
    public BoardState getGameState() {
        return this.model.getCurrentGameState();
    }

    @Override
    public void registerView(final View v) {
       views.add(v);
    }

}
