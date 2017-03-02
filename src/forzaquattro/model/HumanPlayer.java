package forzaquattro.model;
import forzaquattro.utils.MoveException;

/**
 * this Model is the implementation on Player Interface and
 * it is used for creating human player for the game.
 */
public class HumanPlayer implements Player {

    private PlayerPiece piece;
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
    public Move makeMove(final int col, final Game currentGame) throws MoveException {
        // TODO Auto-generated method stub
        if (currentGame == null) {
            throw new IllegalArgumentException("currentGame " + null);
        }
        return currentGame.addpiece(col, this.piece);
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
        return "Player " + this.playerName + " [c=" + this.piece + "]";
    }

    @Override
    public String playerName() {
        // TODO Auto-generated method stub
        return this.playerName;
    }

    @Override
    public Move makeMove(final Game current) throws MoveException {
        // not implemented. this method is used by ComputerPlayer.
        return null;
    }

}
