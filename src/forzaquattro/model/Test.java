package forzaquattro.model;

import static org.junit.Assert.*;
import java.util.List;
import java.util.ArrayList;

public class Test {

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
        b.addmove(0, PlayerPiece.RED);
        b.addmove(0, PlayerPiece.YELLOW);
        b.addmove(2, PlayerPiece.RED);
        b.addmove(1, PlayerPiece.YELLOW);
        b.addmove(3, PlayerPiece.RED);
        b.addmove(0, PlayerPiece.YELLOW);
        b.addmove(4, PlayerPiece.RED);
        b.addmove(1, PlayerPiece.YELLOW);
        b.addmove(5, PlayerPiece.RED);
        // horizontal check state test
        assertEquals(BoardState.REDWON, b.boardState());
        b.reset();
    }
    
    @org.junit.Test
    public void VerticalTest() {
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
        // move validation 
        assertEquals(false, b.addmove(0, PlayerPiece.RED));

        // board full check
        for (int i = 1; i <= b.rowSize(); i++) {
            for (int j = 1; j <= b.colSize(); j++) {
                b.addmove(j, p);
                p = (p == PlayerPiece.RED ? PlayerPiece.YELLOW : PlayerPiece.RED);
            }
        }
        assertEquals(maxmoves, b.moveCount());
        // reset test
        b.reset();
        assertEquals(b.getLastMove(), -1);
        assertEquals(b.moveCount(), 0);
        // test if board columns are resetted.
        assertEquals(true, b.isEmpty());
    }
}
