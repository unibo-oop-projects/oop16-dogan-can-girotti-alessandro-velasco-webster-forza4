package forzaquattro.model;

import java.util.Optional;


/**
 * Implementation of Factory Method pattern.
 */
public final class PlayerFactory {

    /**
     * private constructor.
     */
    private PlayerFactory() {
        super();
    }
    private static final Integer DEF_LEVEL = 5;
    private static final String DEF_HUMAN_NAME = " Human-Player ";

    /**
     * Factory method responsible for creating player object.
     * @param typeOfPlayer - indicate what type of player must be created.
     * @param piece        - Color of player piece.
     * @param name         - Optional set human player name.
     * @param level        - Optional set how good the computer player.
     *                       If not set computer player is set to highest level.
     * @return             - player object.
     */
    public static Player createPlayer(final PlayerType typeOfPlayer, final PlayerPiece piece, final Optional<String> name, final Optional<Integer> level) {
        String humanName = name.isPresent() ? name.get() : DEF_HUMAN_NAME;
        if (typeOfPlayer == PlayerType.HUMAN) {
            return new HumanPlayer(piece, humanName);
        } else if (typeOfPlayer == PlayerType.COMPUTER) {
            Integer clvl = level.isPresent() ? level.get() : DEF_LEVEL;
            return new ComputerPlayer(piece, clvl);
        }
        return null;

    }
}
