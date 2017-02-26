package forzaquattro.view;


/**
 * 
 *
 */
public interface View {

    /**
     * Method called by the controller to draw the current table.
     * @param col
     *              Columns
     * @param row
     *              Rows
     */
    void drawTable(int col, int row);

    /**
     * Method called when player moves.
     * @param row
     *          the row of the current move
     * @param col
     *          the column of the current move
     */
    void drawMove(int col, int row);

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
