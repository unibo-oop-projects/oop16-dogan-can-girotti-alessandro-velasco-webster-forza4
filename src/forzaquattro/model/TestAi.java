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
        Player p1 = new HumanPlayer(PlayerPiece.RED, "t");
        Player c1 = new ComputerPlayer(PlayerPiece.YELLOW, 6);
        Move m = null;
        try {
            //m = c1.makeMove(game);
            game.addpiece(0, p1.getPlayerColorPiece());
            game.addpiece(3, c1.getPlayerColorPiece());
            game.addpiece(0, p1.getPlayerColorPiece());
            game.addpiece(4, c1.getPlayerColorPiece());
            game.addpiece(1, p1.getPlayerColorPiece());
            game.addpiece(5, c1.getPlayerColorPiece());
            game.addpiece(0, p1.getPlayerColorPiece());
            m = c1.generatemove(game);
            System.out.println(m.getColIndex());
            assertEquals(2, m.getColIndex());
            game.addpiece(m.getColIndex(), c1.getPlayerColorPiece());
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        //assertEquals(4, m.getColIndex());
        assertEquals(BoardState.YELLOWWON, game.getCurrentGameState());
    }

}
