/**
 * 
 */
package forzaquattro.model;

import forzaquattro.utils.MoveException;

/**
 *
 */
public interface Player {
    /**
     * @return if the current player is either human or computer.
     */
    PlayerType getType();

    /**
     * @return color of player piece.
     */
    PlayerPiece getPlayerColorPiece();

    /**
     * @return player name.
     */
    String playerName();
    
    /**
     * Not implmented for human player.
     * @param current
     * @return - best possible move.
     */
    Move generatemove(final Game current);
}