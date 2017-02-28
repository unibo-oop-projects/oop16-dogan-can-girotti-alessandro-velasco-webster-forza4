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
         * - - - - - - - 
         * - - - - - - - 
         * - - - - - - -
         * Y - - - - - -
         * Y Y - - - - -
         * R Y R R R R -
         */
        System.out.println("horizontalTest");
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
        b.drawBoard();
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
         * - - - - - - - 
         * Y - - - - - - 
         * Y - - - - - -
         * Y - - - R - -
         * Y Y - - R - -
         * R Y R R R - -
         */
        System.out.println("verticalTest");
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
        b.drawBoard();
        b.reset();
    }

    @org.junit.Test
    public void diagonalTestBackward () {
        Board b = new BoardImpl(6, 7);
        /*
         * - - - - - - - 
         * - - - - - - - 
         * Y - - - - - -
         * R Y - - - - -
         * R Y Y - - - -
         * R R R Y - - -
         */
        System.out.println("diagonalTestBackward");
        try {
            b.addmove(0, PlayerPiece.RED);
            b.addmove(3, PlayerPiece.YELLOW);
            b.addmove(2, PlayerPiece.RED);
            b.addmove(2, PlayerPiece.YELLOW);
            b.addmove(1, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(0, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(0, PlayerPiece.RED);
            b.addmove(0, PlayerPiece.YELLOW);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        assertEquals(BoardState.YELLOWWON, b.boardState());
        b.drawBoard();
    }
    
    @org.junit.Test
    public void diagonalTestForward () {
        Board b = new BoardImpl(6, 7);
        /*
         * - - - - - - - 
         * - - - - - - - 
         * - - - R - - -
         * - R R Y - - -
         * - R Y R - - -
         * R Y Y Y - - -
         */
        System.out.println("diagonalTestForward");
        try {
            b.addmove(0, PlayerPiece.RED);
            b.addmove(1, PlayerPiece.YELLOW);
            b.addmove(1, PlayerPiece.RED);
            b.addmove(2, PlayerPiece.YELLOW);
            b.addmove(1, PlayerPiece.RED);
            b.addmove(2, PlayerPiece.YELLOW);
            b.addmove(2, PlayerPiece.RED);
            b.addmove(3, PlayerPiece.YELLOW);
            b.addmove(3, PlayerPiece.RED);
            b.addmove(3, PlayerPiece.YELLOW);
            b.addmove(3, PlayerPiece.RED);
        } catch (MoveException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        assertEquals(BoardState.REDWON, b.boardState());
        b.drawBoard();
    }

    @org.junit.Test
    public void exceptionTests() {
        Board b = new BoardImpl(6, 7);
        PlayerPiece p = PlayerPiece.RED;

        try {
            b.addmove(-1, p);
        } catch (MoveException e) {
            assertEquals("Colonna non valida! Impostare colonna con valore tra 0 e " + 6, e.getMessage());
        }
        try {
            b.addmove(0, p);
            b.addmove(0, p);
        } catch (MoveException e) {
            assertEquals("Un giocatore non puo' giocare 2 volte di seguito!", e.getMessage());
        }
        // reset test
        b.reset();
        assertEquals(b.getLastMove(), -1);
        assertEquals(b.moveCount(), 0);
        // test if board columns are resetted.
        assertEquals(true, b.isEmpty());
        
    }
}
