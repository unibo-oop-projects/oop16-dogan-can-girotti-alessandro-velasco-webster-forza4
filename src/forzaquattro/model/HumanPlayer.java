package forzaquattro.model;

/**
 * this Model is the implementation on Player Interface and
 * it is used for creating human player for the game.
 */
public class HumanPlayer implements Player {

    private PlayerPiece piece;
    private int move;

    private String playerName;

    /**
     * HumanPlayer class constructor.
     * @param p - PlayerPiece color.
     * @param name - Human player name
     */
    public HumanPlayer(final PlayerPiece p, final String name) {
        this.piece = p;
        this.playerName = name;
    }

    @Override
    public Boolean makeMove(final Game currentGame) {
        // TODO Auto-generated method stub
        if (currentGame == null) {
            throw new IllegalArgumentException("currentGame " + null);
        }
        return currentGame.setMove(this.move, this.piece);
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

    @Override
    public void setPlayerMove(final int col) {
        // TODO Auto-generated method stub
        this.move = col;
    }

}
