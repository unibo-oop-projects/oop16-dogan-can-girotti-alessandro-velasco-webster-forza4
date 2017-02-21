package forzaquattro.model;

import java.util.Optional;


/**
 * Implementation of Factory Method pattern.
 */
public class PlayerFacotry {
    /**
     * Factory method responsible for creating player object.
     * @param typeOfPlayer - indicate what type of player must be created.
     * @param piece - Color of player piece.
     * @param name - Optional set human player name.
     * @return - player object.
     */
    public static Player createPlayer(final PlayerType typeOfPlayer, final PlayerPiece piece, final Optional<String> name) {
        String humanName = name.isPresent() ? name.get() : " Human-Player ";
        if (typeOfPlayer == PlayerType.HUMAN) {
            return new HumanPlayer(piece, humanName);
        } else if (typeOfPlayer == PlayerType.COMPUTER) {
            return new ComputerPlayer(piece);
        }
        return null;

    }
}
