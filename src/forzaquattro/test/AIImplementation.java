package forzaquattro.test;

//CHECKSTYLE:OFF
import static org.junit.Assert.*;

import forzaquattro.model.BoardState;
import forzaquattro.model.ComputerPlayer;
import forzaquattro.model.Game;
import forzaquattro.model.GameType;
import forzaquattro.model.GameVariant;
import forzaquattro.model.HumanPlayer;
import forzaquattro.model.Move;
import forzaquattro.model.Player;
import forzaquattro.model.PlayerPiece;
import forzaquattro.utils.MoveException;

public class AIImplementation {
    
    @org.junit.Test
    public void testwin() {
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
    @org.junit.Test
    public void teststopopfromwinning() {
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
            game.addpiece(1, c1.getPlayerColorPiece());
            game.addpiece(0, p1.getPlayerColorPiece());
            m = c1.generatemove(game);
            System.out.println(m.getColIndex());
            assertEquals(0, m.getColIndex());
            game.addpiece(m.getColIndex(), c1.getPlayerColorPiece());
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        //assertEquals(4, m.getColIndex());
        assertEquals(BoardState.STILL_PLAYING, game.getCurrentGameState());
    }
    
    @org.junit.Test
    public void gomukuai() {
        Game game = new Game(GameType.PvsC, GameVariant.Attenta);
        Player p1 = new HumanPlayer(PlayerPiece.RED, "t");
        Player c1 = new ComputerPlayer(PlayerPiece.YELLOW, 6);
        Move m = null;
        try {
            //m = c1.makeMove(game);
            game.addpiece(3, 0, p1.getPlayerColorPiece());
            game.addpiece(4, 4, c1.getPlayerColorPiece());            // computer defined move
            game.addpiece(0, 8, p1.getPlayerColorPiece());
            game.addpiece(3, 5, c1.getPlayerColorPiece());            // computer defined move
            game.addpiece(1, 8, p1.getPlayerColorPiece());
            game.addpiece(5, 3, c1.getPlayerColorPiece());            // computer defined move
            game.addpiece(2, 6, p1.getPlayerColorPiece());
            //game.addpiece(6, 2, c1.getPlayerColorPiece());
            
            m = c1.generatemove(game);
            game.getCurrentBoard().drawBoard();
            //System.out.println(m.getRowIndex() + " " + m.getColIndex() );
            assertEquals(2, m.getColIndex());
            assertEquals(6, m.getRowIndex());

        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        //assertEquals(4, m.getColIndex());
        assertEquals(BoardState.YELLOWWON, game.getCurrentGameState());
        
    }
}
