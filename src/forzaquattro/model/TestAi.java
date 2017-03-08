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
        Player p1 = PlayerFactory.createPlayer(PlayerType.HUMAN, PlayerPiece.RED, Optional.empty(), Optional.empty());
        Player c1 = PlayerFactory.createPlayer(PlayerType.COMPUTER, PlayerPiece.YELLOW, Optional.empty(), Optional.empty());
        Move m = null;
        try {
            game.addpiece(0, p1.getPlayerColorPiece());
            game.addpiece(3, c1.getPlayerColorPiece());
            game.addpiece(0, p1.getPlayerColorPiece());
            game.addpiece(4, c1.getPlayerColorPiece());
            game.addpiece(1, p1.getPlayerColorPiece());
            game.addpiece(5, c1.getPlayerColorPiece());
            game.addpiece(0, p1.getPlayerColorPiece());
            m = c1.makeMove(game);
            game.addpiece(0, p1.getPlayerColorPiece());
            m = c1.makeMove(game);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        assertEquals(4, m.getColIndex());
    }

}
