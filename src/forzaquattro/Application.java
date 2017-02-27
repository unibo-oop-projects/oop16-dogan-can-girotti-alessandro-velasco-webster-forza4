package forzaquattro;

import forzaquattro.controller.Controller;
import forzaquattro.controller.ControllerImpl;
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

        Controller c = new ControllerImpl();
        View v = new ViewImpl(c);
        c.registerView(v);
        Menu menu = new MenuImpl(c);
        menu.showMenu();

    }

}
