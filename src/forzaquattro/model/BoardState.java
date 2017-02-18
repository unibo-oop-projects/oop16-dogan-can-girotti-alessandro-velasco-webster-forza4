package forzaquattro.model;

/**
 * 
 *
 */
public enum BoardState {
    /**
     * current game has no winner.
     */
    NOWINNER,

    /**
     * Player red piece won.
     */
    REDWON,

    /**
     * Yellow piece won the game. 
     */
    YELLOWWON,

    /**
     * Player with red piece won 
     */
    DRAW
}