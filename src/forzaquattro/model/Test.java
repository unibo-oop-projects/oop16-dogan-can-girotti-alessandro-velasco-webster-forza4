package forzaquattro.model;

import static org.junit.Assert.*;
import java.util.List;

import forzaquattro.utils.MoveException;

import java.util.ArrayList;

public class Test {

    /**
     * test for horizontal piece winning positions.
     */
    @org.junit.Test
    public void horizontalTest() {
        Board b = new BoardImpl(6, 7);
        /*
         * 
         * 
         * - - - - - - - 
         * - - - - - - - 
         * - - - - - - -
         * Y - - - - - -
         * Y Y Y - - - -
         * R Y R R R R -
         */
        try {
            b.addmove(0, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
            b.addmove(2, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(3, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
            b.addmove(4, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(5, PlayerPiece.RED);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // horizontal check state test
        assertEquals(BoardState.REDWON, b.boardState());
        b.reset();
    }

    /**
     * use for testing vertical winning pieces.
     */
    @org.junit.Test
    public void verticalTest() {
        Board b = new BoardImpl(6, 7);
        assertEquals(true, b.isEmpty());
        /*
         * 
         * 
         * - - - - - - - 
         * Y - - - - - - 
         * Y - - - - - -
         * Y - - - R - -
         * Y Y - - R - -
         * R Y R R R - -
         */
        try {
            b.addmove(0, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
            b.addmove(2, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(3, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
            b.addmove(4, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(4, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
            b.addmove(4, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        // horizontal check state test
        assertEquals(BoardState.YELLOWWON, b.boardState());
        b.reset();
    }

    @org.junit.Test
    public void diagonalTest () {
        Board b = new BoardImpl(6, 7);
    }

    @org.junit.Test
    public void otherTests() {
        Board b = new BoardImpl(6, 7);
        PlayerPiece p = PlayerPiece.RED;
        int maxmoves = 6 * 7;
       
        assertEquals(maxmoves, b.moveCount());
        // reset test
        b.reset();
        assertEquals(b.getLastMove(), -1);
        assertEquals(b.moveCount(), 0);
        // test if board columns are resetted.
        assertEquals(true, b.isEmpty());
    }
}
