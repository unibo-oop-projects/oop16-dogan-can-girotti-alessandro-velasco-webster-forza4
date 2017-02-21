package forzaquattro.model;

public class HumanPlayer implements Player {

    private PlayerPiece piece;
    private int move;
    
    private String playerName;
    
    protected HumanPlayer(PlayerPiece p, String name){
        this.piece = p;
        this.playerName = name;
    }

    @Override
    public int makeMove(int col) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public PlayerType getType() {
        // TODO Auto-generated method stub
        return PlayerType.HUMAN;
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
        return "Player " + this.playerName + " [c=" + this.piece + ", nextMoveCol=" + this.move + "]";
    }

    @Override
    public String playerName() {
        // TODO Auto-generated method stub
        return this.playerName;
    }

}
