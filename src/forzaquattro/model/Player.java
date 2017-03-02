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
     * this method update the current game by putting the piece to the selected column (col).
     * @param current - current game object.
     * @return - <code>Row Number</code> if move play is valid.
     * @throws MoveException -.
     */
    Move makeMove(Game current) throws MoveException;

    /**
     * this method update the current game by putting the piece to the selected column (col).
     * @param col - number column where to drop piece.
     * @param current - current game object.
     * @return - <code>Row Number</code> if move play is valid.
     * @throws MoveException -.
     */
    Move makeMove(int col, Game current) throws MoveException;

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
}