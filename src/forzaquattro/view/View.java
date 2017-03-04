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
     */
    void matchFinished();

    /**
     * Method called by the controller to get the option menu.
     * @return
     *          the option menu
     */
    MenuManager getMenu();

    /**
     * Method called by the View to set the option menu.
     * @param menu
     *              the option menu
     */
    void setMenu(MenuManager menu);

    /**
     * Method called by the controller when the user choose an already full column.
     */
    void showWrongMoveMessage();
}
