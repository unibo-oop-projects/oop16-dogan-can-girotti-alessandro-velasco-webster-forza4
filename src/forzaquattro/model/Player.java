/**
 * 
 */
package forzaquattro.model;

/**
 *
 */
public interface Player {
    /**
     * this method update the current game by putting the piece to the selected column 
     * set by the method setPlayerMove().
     * @param current - current game object.
     * @return - <code>true</code> if move play is valid otherwise <code>false</code>..
     */
    Boolean makeMove(Game current);

    /**
     * this method set where the player will drop his next piece.
     * @param col - number column where to drop piece.
     */
    void setPlayerMove(int col);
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