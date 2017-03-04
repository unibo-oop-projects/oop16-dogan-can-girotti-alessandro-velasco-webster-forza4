package forzaquattro.view;

import forzaquattro.controller.Controller;

/**
 * Implementations of the menus of the game.
 *
 */
public final class MenuManagerImpl implements MenuManager {


    private final Controller controller;
    private StartMenu startMenu;
    private NewGameMenu newGameMenu;
    private StatsMenu statsMenu;


    /**
     * This is only to get the controller reference.
     * @param c
     *          The controller to which communicate the settings of the game.
     */
    public MenuManagerImpl(final Controller c) {
        this.controller = c;
        this.startMenu = new StartMenu(this);
        this.newGameMenu = new NewGameMenu(this.controller);
        this.statsMenu = new StatsMenu(this.controller);

    }
    @Override
    public void showMenu() {
       this.startMenu.show();
    }

    @Override
    public void showNewGameMenu() {

        this.newGameMenu.show();
    }

    @Override
    public void showStats() {
            System.out.println(this.controller.getStatsManager().getStats());
            new StatsMenu(this.controller).show();
    }

}
