package forzaquattro.view;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import forzaquattro.controller.Controller;
import forzaquattro.controller.Controller.Difficult;
import forzaquattro.model.BoardState;
import forzaquattro.model.GameType;

/**
 * 
 *
 */
public class Stats implements Serializable {
    private static final long serialVersionUID = 5110169621877457671L;
    private Map<Controller.Difficult, List<Integer>> mapP1vsP2 = new HashMap<>();
    private static final int WON_INDEX = 0;
    private static final int LOST_INDEX = 1;
    private static final int PAREGGIO_INDEX = 2;

    // only for testing 
    public Stats() {
        this.mapP1vsP2.put(Difficult.EASY, Arrays.asList(2, 8, 0));
        this.mapP1vsP2.put(Difficult.MEDIUM, Arrays.asList(2, 14, 4));
        this.mapP1vsP2.put(Difficult.HARD, Arrays.asList(0, 20, 1));
    }

    /**
     * Method to get how many matches player1 won.
     * @param d
     *          The difficult 
     * @param gt
     *          get stats of a specific game type (PvsP or PvsC)
     * @return
     *          Number of the won matches
     */
    public int getWons(final Controller.Difficult d, final GameType gt) {
        return this.getFromMap(d, WON_INDEX);
    }

    /**
     * Method to get how many matches player1 lost.
     * @param d
     *          The difficult 
     * @return
     *          Number of the lost matches
     */
    public int getLosts(final Controller.Difficult d) {
        return this.getFromMap(d, LOST_INDEX);
    }

    public int getPareggi(final Controller.Difficult d) {
        return this.getFromMap(d, PAREGGIO_INDEX);
    }

    @Override
    public String toString() {
        return "Stats: "+ this.mapP1vsP2;
    }
    
    private int getFromMap(final Controller.Difficult d, final int index) {
        return this.mapP1vsP2.get(d).get(index);
    }
}
