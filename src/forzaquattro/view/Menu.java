package forzaquattro.view;

/**
 * This is the interface for the starting game menu.
 *
 */
public interface Menu {

    /**
     * Shows the first menu.
     *      Options: New Game, Statistics, Exit.
     */
    void showMenu();

    /**
     * Shows the new game menu.
     *      Options: Forza4 / Forza5 , PvsP, PvsC
     */
    void showNewGameMenu();
}
