package forzaquattro.controller;

import forzaquattro.model.Board;
import forzaquattro.model.BoardState;
import forzaquattro.model.PlayerPiece;
import forzaquattro.view.View;

/**
 * Implements the Controller interface.
 * 
 *
 */
public class ControllerImpl implements Controller {

    private Board model;
    private View view;


    public ControllerImpl(View v, Board b) {
        this.model = b;
        this.view = v;
        
        
        
        
    }

    @Override
    public void setSettings(final int variant, final PlayerSetting p, final Difficult d) {
        switch(variant) {
            case 4:
                 this.model.create(6, 7);
                 break;
            case 5:
                this.model.create(7, 9);
            default:
        }
    }

    @Override
    public PlayerPiece getCurrentPlayer() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void newMove(int col) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public BoardState getGameState() {
        // TODO Auto-generated method stub
        return null;
    }

}
