package forzaquattro.controller;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;

import forzaquattro.model.Board;
import forzaquattro.model.BoardState;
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

    private Board model;
    private final Collection<View> views = Collections.synchronizedCollection(new LinkedList<>());


    /**
     * The constructor of the Controller.
     * @param b
     *          The Model passed as argument
     */
    public ControllerImpl(final Board b) {
        this.model = b;

    }

    @Override
    public void setSettings(final int variant, final PlayerSetting p, final Difficult d) {
        switch(variant) {
            case 4:
          //       this.model.setVariant();
                 break;
            case 5:
         //       this.model.create(7, 9);
            default:
        }
    }

    @Override
    public PlayerPiece getCurrentPlayer() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void newMove(final int col) {
    //    this.model.addmove(col, model.getCurrentPlayer() );
    }

    @Override
    public BoardState getGameState() {
        return this.model.boardState();
    }

    @Override
    public void registerView(final View v) {
       views.add(v);
    }

}
