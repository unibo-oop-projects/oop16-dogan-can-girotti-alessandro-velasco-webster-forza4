package forzaquattro.model;

import java.util.List;
import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

/**
 * 
 */
public class ComputerPlayer implements Player {

    private int move;
    private PlayerPiece piece;
    private int aiLevel;
    private Board board;

    /**
     * 
     * @param piece - Computer Piece.
     * @param compLevel - define how strong the computer level is.
     */
    public ComputerPlayer(final PlayerPiece piece, final int compLevel) {
        this.piece = piece;
        this.aiLevel = compLevel;
    }

    @Override
    public PlayerType getType() {
        // TODO Auto-generated method stub
        return PlayerType.COMPUTER;
    }

    @Override
    public PlayerPiece getPlayerColorPiece() {
        // TODO Auto-generated method stub
        return this.piece;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return "Computer [c=" + this.piece + ", nextMoveCol=" + this.move + "]";
    }

    @Override
    public String playerName() {
        // TODO Auto-generated method stub
        return " Computer (AI) ";
    }

    @Override
    public Move makeMove(final Game current) throws MoveException {
        if (current == null) {
            throw new IllegalArgumentException("currentGame " + null);
        }
        this.board = (Board) current.getCurrentBoard().clone();
        generateMove();
        return current.addpiece(this.move, this.piece);
    }

    /**
     * this method will generate computer possible move
     */
    private void generateMove() {
        this.alphabeta(aiLevel, Utility.getColorPieceEquivalentInInt(this.piece), Integer.MIN_VALUE, Integer.MAX_VALUE, true);
    }


    private int alphabeta(final int depth, final int pl, final int minval, final int maxval, Boolean maximize) {

        return 0;
    }

    @Override
    public Move makeMove(final int col, final Game current) throws MoveException {
        // not implemented. this method is for human player
        return null;
    }

}
