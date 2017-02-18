package forzaquattro.view;


/**
 * 
 *
 */
public interface View {

    /**
     * Method called when player moves.
     * @param col
     *          the column of the current move
     */
    void drawMove(int col);

    /**
     * Method called by the controller when the match is finished.
     * @return
     *          the state of the match
     */
    MatchState matchFinished();

    /**
     * States of the match when ended.
     *
     */
    enum MatchState {
        DRAW,
        YELLOW_WON,
        RED_WON
    }
}
