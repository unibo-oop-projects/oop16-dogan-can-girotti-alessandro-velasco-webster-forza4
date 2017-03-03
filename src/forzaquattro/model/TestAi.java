package forzaquattro.model;

//CHECKSTYLE:OFF
import static org.junit.Assert.*;

import java.util.Optional;

import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

public class TestAi {
    
    @org.junit.Test
    public void test() {
        Game game = new Game(GameType.PvsC, GameVariant.C4);
        Player c1 = PlayerFactory.createPlayer(PlayerType.COMPUTER, PlayerPiece.RED, Optional.empty(), Optional.empty());
        Player c2 = PlayerFactory.createPlayer(PlayerType.COMPUTER, PlayerPiece.YELLOW, Optional.empty(), Optional.empty());
        Move m = null;
        try {
            m = c1.makeMove(game);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        assertEquals(4, m.getColIndex());
    }

}
