package forzaquattro.controller;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import forzaquattro.controller.Controller.Difficult;
import forzaquattro.model.GameVariant;

/**
 * 
 *
 */
public class Stats implements Serializable {
    private static final long serialVersionUID = 4407384113050149929L;
    private static final int WON_INDEX = 0;
    private static final int LOST_INDEX = 1;
    private static final int DRAW_INDEX = 2;
    private Map<GameVariant, Map<Controller.Difficult, List<Integer>>> mapPvsC = new HashMap<>();
    private Map<GameVariant, List<Integer>> mapPvsP = new HashMap<>();

    /** 
     * Constructs the stats map.
     *
     */
    public Stats() {
        for (GameVariant g: GameVariant.values()) {
            this.mapPvsC.put(g, new HashMap<>());

            this.mapPvsC.get(g).put(Difficult.EASY, Arrays.asList(0, 0, 0));
            this.mapPvsC.get(g).put(Difficult.MEDIUM, Arrays.asList(0, 0, 0));
            this.mapPvsC.get(g).put(Difficult.HARD, Arrays.asList(0, 0, 0));

            this.mapPvsP.put(g, Arrays.asList(0, 0, 0));
        }

    }

    /**
     * Method to get how many matches player1 won vs Computer.
     * @param d
     *          The difficult 
     * @param v
     *          The variant
     * @return
     *          Number of the won matches
     */
    public int getWons(final GameVariant v, final Controller.Difficult d) {
        return this.getFromMap(v, d, WON_INDEX);
    }

    /**
     * Method to get how many matches player1 lost.
     * @param d
     *          The difficult 
     * @param v
     *          The variant 
     * @return
     *          Number of the lost matches
     */
    public int getLosts(final GameVariant v, final Controller.Difficult d) {
        return this.getFromMap(v, d, LOST_INDEX);
    }

    /**
     * Method to get how many matches finished draw.
     * @param d
     *          The difficult 
     * @param v
     *          The variant 
     * @return
     *          Number of the lost matches
     */
    public int getDraws(final GameVariant v, final Controller.Difficult d) {
        return this.getFromMap(v, d, DRAW_INDEX);
    }

    /**
     * Adds a won match to stats.
     * @param d 
     *          the current difficult of the game
     * @param v
     *          The variant 
     */
    public void addWon(final GameVariant v, final Controller.Difficult d) {
        this.mapPvsC.get(v).get(d).set(WON_INDEX, this.mapPvsC.get(v).get(d).get(WON_INDEX) + 1);
    }

    /**
     * Adds a lost match to stats.
     * @param d the current difficult of the game
     * @param v
     *          The variant 
     */
    public void addLost(final GameVariant v, final Controller.Difficult d) {
        this.mapPvsC.get(v).get(d).set(LOST_INDEX, this.mapPvsC.get(v).get(d).get(LOST_INDEX) + 1);
    }

    /**
     * Adds a draw match to stats.
     * @param d the current difficult of the game
     * @param v
     *          The variant 
     */
    public void addDraw(final GameVariant v, final Controller.Difficult d) {
        this.mapPvsC.get(v).get(d).set(DRAW_INDEX, this.mapPvsC.get(v).get(d).get(DRAW_INDEX) + 1);
    }

    /**
     * 
     * @param d the difficult
     * @return total number of matches played vs Computer
     * @param v
     *          The variant 
     */
    public int getTotalMatches(final GameVariant v, final Controller.Difficult d) {
        return this.getWons(v, d) + this.getLosts(v, d) + this.getDraws(v, d);
    }

    /**
     * 
     * @param d the difficult
     * @param v
     *          The variant 
     * @return the percentage of wons
     */
    public double getWonPerc(final GameVariant v, final Controller.Difficult d) {
        return this.getWons(v, d) / this.getTotalMatches(v, d);
    }
    @Override
    public String toString() {
        return "Stats PvsComputer: " + this.mapPvsC + "\n Stats PvsPlayer: " + this.mapPvsP;
    }

    private int getFromMap(final GameVariant v, final Controller.Difficult d, final int index) {
        return this.mapPvsC.get(v).get(d).get(index);
    }
}
