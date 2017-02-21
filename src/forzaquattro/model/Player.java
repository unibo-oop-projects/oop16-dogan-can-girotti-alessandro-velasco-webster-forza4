/**
 * 
 */
package forzaquattro.model;

/**
 *
 */
public interface Player {
    /**
     * @param col
     * @return type int.
     */
    int makeMove(int col);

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