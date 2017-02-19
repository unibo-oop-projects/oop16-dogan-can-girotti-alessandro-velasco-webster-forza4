package forzaquattro;

import forzaquattro.controller.Controller;
import forzaquattro.controller.ControllerImpl;
import forzaquattro.model.Board;
import forzaquattro.model.BoardImpl;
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

        Board b = new BoardImpl();
        View v = new ViewImpl();
        Controller c = new ControllerImpl(b);

    }

}
