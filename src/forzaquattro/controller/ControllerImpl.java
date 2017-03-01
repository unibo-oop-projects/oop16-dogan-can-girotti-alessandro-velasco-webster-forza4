package forzaquattro.controller;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import forzaquattro.model.BoardState;
import forzaquattro.model.Game;
import forzaquattro.model.GameType;
import forzaquattro.model.GameVariant;
import forzaquattro.model.PlayerPiece;
import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;
import forzaquattro.view.View;

/**
 * Implements the Controller interface.
 * 
 * The Controller of the application takes care of the communication between view and model.
 * 
 *
 */
public class ControllerImpl implements Controller {

    private Game model;
    private PlayerPiece currentPlayer = PlayerPiece.RED;    // Player1 starts the game and is always red
    private final Collection<View> views = Collections.synchronizedCollection(new LinkedList<>());

    private static final int FORZA4 = 4;
    private static final int FORZA5 = 5;
    private static final int FORZA4ROWS = 6;
    private static final int FORZA4COLS = 7;
    private static final int FORZA5ROWS = 7;
    private static final int FORZA5COLS = 9;
    /**
     * The constructor of the Controller.
     *          The Model passed as argument
     */
    public ControllerImpl() {
    }

    @Override
    public void setSettings(final int variant, final GameType gt, final Difficult d) {
        switch(variant) {
            case FORZA4:
                    this.model = new Game(gt, GameVariant.C4);
//                    this.model = new Game(FORZA4COLS, FORZA4ROWS, gt);
                    this.views.forEach(e -> e.drawTable(FORZA4COLS, FORZA4ROWS));
                 break;
            case FORZA5:
                    this.model = new Game(gt, GameVariant.C5);
//                  this.model = new Game(FORZA5COLS, FORZA5ROWS, gt);
                this.views.forEach(e -> e.drawTable(FORZA5COLS, FORZA5ROWS));
                break;
            default:
        }
    }

    @Override
    public PlayerPiece getCurrentPlayer() {
//      return this.model.getCurrentPlayer();
        return this.currentPlayer;
    }

    @Override
    public void newMove(final int col) {
        try {
            int row = this.model.addpiece(col, this.getCurrentPlayer()).getRowIndex();
            this.currentPlayer = Utility.getOpponentPiece(this.currentPlayer);
            this.views.forEach(e -> e.drawMove(col, row));

            if (!this.getMatchResult().equals(BoardState.STILL_PLAYING)) {
                System.out.println("Game finished. Result: " + getMatchResult());
            }

        } catch (MoveException e) {
//            this.views.forEach(e -> e.showWrongMoveMessage());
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

    private BoardState getMatchResult(){
        return this.model.getCurrentBoard().boardState();
    }
}
