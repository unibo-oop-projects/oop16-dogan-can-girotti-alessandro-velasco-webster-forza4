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
    private static final  int DEFAULTROWS = 6;
    private static final int DEFAULTCOLS = 7;

    private Application() {
    }

    /**
     * 
     * @param args
     *              unused
     */
    public static void main(final String[] args) {
        System.out.println("Starting Forza4 application...");

        Board b = new BoardImpl(DEFAULTROWS, DEFAULTCOLS);
        View v = new ViewImpl();
        Controller c = new ControllerImpl(b);
        c.registerView(v);

    }

}
