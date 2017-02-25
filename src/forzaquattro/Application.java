package forzaquattro;

import forzaquattro.controller.Controller;
import forzaquattro.controller.Controller.Difficult;
import forzaquattro.controller.ControllerImpl;
import forzaquattro.model.GameType;
import forzaquattro.view.Menu;
import forzaquattro.view.MenuImpl;
import forzaquattro.view.View;
import forzaquattro.view.ViewImpl;

/**
 * This Class contains the main method that initializes the application.
 *
 */
public final class Application {

    private Application() {
    }

    /**
     * 
     * @param args
     *              unused
     */
    public static void main(final String[] args) {
        System.out.println("Starting Forza4 application...");

        View v = new ViewImpl();
        Controller c = new ControllerImpl();
        c.registerView(v);

        //Theese are for starting application before the Game Menu is implemented in View. (and also for testing purposes)
        GameType g = GameType.PvsC;
        Difficult d = Difficult.EASY;
        c.setSettings(4, g, d);
        
        
        Menu menu = new MenuImpl();
        menu.showMenu();

    }

}
