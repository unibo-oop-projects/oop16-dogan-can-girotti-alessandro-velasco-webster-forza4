package forzaquattro.model;

public class ComputerPlayer implements Player {

    private int move;
    private PlayerPiece piece;
    
    public ComputerPlayer(PlayerPiece piece) {
        this.piece = piece;
    }
    
    @Override
    public int makeMove(int col) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public PlayerType getType() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public PlayerPiece getPlayerColorPiece() {
        // TODO Auto-generated method stub
        return null;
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
}
