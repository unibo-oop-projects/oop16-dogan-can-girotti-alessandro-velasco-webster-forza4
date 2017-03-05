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
import forzaquattro.view.MenuManager;
import forzaquattro.view.View;

/**
 * Implements the Controller interface.
 * 
 * The Controller of the application takes care of the communication between view and model.
 * 
 *
 */
public class ControllerImpl implements Controller {

    private static final int FORZA4ROWS = 6;
    private static final int FORZA4COLS = 7;
    private static final int FORZA5ROWS = 7;
    private static final int FORZA5COLS = 9;
    private Game model;
    private Collection<View> views = Collections.synchronizedCollection(new LinkedList<>());
    private PlayerPiece currentPlayer = PlayerPiece.RED;    // Player1 starts the game and is always red
    private Difficult currentDifficult;
    private GameType currentGameType;
    private GameVariant currentGameVariant;
    private StatsManager sm;
    private MenuManager mm;

    /**
     * The constructor of the Controller.
     */
    public ControllerImpl() {
        this.sm = new StatsManager();
    }

    @Override
    public void setSettings(final GameVariant gv, final GameType gt, final Difficult d) {
        this.currentDifficult = d;
        this.currentGameType = gt;
        this.currentGameVariant = gv;

        for (GameVariant g: GameVariant.values()) {

            if (gv.equals(g)) {
                this.model = new Game(gt, gv);

                if (gv.equals(GameVariant.C5)) {
                    this.views.forEach(e -> e.drawTable(FORZA5COLS, FORZA5ROWS));
                } else {
                    this.views.forEach(e -> e.drawTable(FORZA4COLS, FORZA4ROWS));
                }
            }
        }
    }

    @Override
    public PlayerPiece getCurrentPlayer() {
        return this.currentPlayer;
    }

    @Override
    public MenuManager getMenuManager() {
        for (View v: this.views) {
            this.mm = v.getMenu();
            if (this.mm != null) {
                break;
            }
        }
        return this.mm;
    }

    @Override
    public void newMove(final int col) {
        try {
            int row = this.model.addpiece(col, this.getCurrentPlayer()).getRowIndex(); // exception may be thrown here

            this.views.forEach(e -> e.drawMove(col, row));
            this.currentPlayer = Utility.getOpponentPiece(this.currentPlayer);

            if (!this.getMatchResult().equals(BoardState.STILL_PLAYING)) { // match is over
                BoardState b = this.getMatchResult();
                System.out.println("Game finished. Result: " + b); // log
                switch (b) {
                    case REDWON:
                            this.sm.getStats().addWon(this.currentGameVariant, this.currentGameType,  this.currentDifficult);
                            break;
                    case YELLOWWON:
                            this.sm.getStats().addLost(this.currentGameVariant, this.currentGameType,  this.currentDifficult);
                            break;
                    default:
                            this.sm.getStats().addDraw(this.currentGameVariant, this.currentGameType,  this.currentDifficult);
                }
                this.currentPlayer = PlayerPiece.RED; // reset first player to RED
                this.sm.writeStats(this.sm.getStats());
                this.views.forEach(e -> e.matchFinished());
            }

        } catch (MoveException me) {
            this.views.forEach(e -> e.showWrongMoveMessage());
        }
    }

    @Override
    public void registerView(final View v) {
       views.add(v);
    }

    @Override
    public StatsManager getStatsManager() {
        return this.sm;
    }

    private BoardState getMatchResult() {
        return this.model.getCurrentGameState();
    }
}
