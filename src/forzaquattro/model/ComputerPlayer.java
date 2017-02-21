package forzaquattro.model;

/**
 * 
 */
public class ComputerPlayer implements Player {

    private int move;
    private PlayerPiece piece;
    private int aiLevel;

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
    public Boolean makeMove(final Game current) {
        if (current == null) {
            throw new IllegalArgumentException("currentGame " + null);
        }
        generateMove();
        return current.setMove(this.move, this.piece);
    }

    @Override
    public void setPlayerMove(final int col) {
        // no implementation since computer move is generated automatically.
    }

    /**
     * this method will generate computer possible move
     */
    private void generateMove() {

    }
}
