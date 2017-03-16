package forzaquattro.model;

/**
 * Manage Player creation.
 */
public class PlayerFactory {

    /**
     * Create human player.
     * @param name - name of player.
     * @param color - color of used piece by player.
     * @return - Human Type Player.
     */
    public Player getHumanPlayer(final String name, final PieceColor color) {
        return new HumanPlayer(color, name);
    }

    /**
     * Create Computer player.
     * @param color - color of used piece by player.
     * @param aiLevel - how strong can computer be.
     * @return  - Computer Type Player.
     */
    public Player getComputerPlayer(final PieceColor color, final int aiLevel) {
        return new ComputerPlayer(color, aiLevel);
    }
}
