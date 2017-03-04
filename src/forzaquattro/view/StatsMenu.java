package forzaquattro.view;

import forzaquattro.controller.Controller;
import forzaquattro.controller.StatsManager;

/**
 * 
 *
 */
public class StatsMenu implements Menu {

    private StatsManager sm;

    /**
     * 
     * @param c
     */
    public StatsMenu(final Controller c) {
        this.sm = c.getStatsManager();
    }

    @Override
    public void show() {
        
    }

}
