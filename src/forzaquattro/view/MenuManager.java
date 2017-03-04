package forzaquattro.view;

/**
 * This is the interface for the starting game menu.
 *
 */
public interface MenuManager {

    /**
     * Shows the first menu.
     *      Options: New Game, Statistics, Exit.
     */
    void showMenu();

    /**
     * Shows the new game menu.
     *      Options: Forza4 / Forza5 , PvsP, PvsC  , Difficult (EASY, MEDIUM, HARD)
     */
    void showNewGameMenu();


    /**
     * Shows a window with the statistics.
     */
    void showStats();
}
