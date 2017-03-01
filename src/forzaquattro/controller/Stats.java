package forzaquattro.controller;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import forzaquattro.controller.Controller.Difficult;

/**
 * 
 *
 */
public class Stats implements Serializable {

    private static final long serialVersionUID = 4407384113050149929L;
    private static final int WON_INDEX = 0;
    private static final int LOST_INDEX = 1;
    private static final int DRAW_INDEX = 2;
    private Map<Controller.Difficult, List<Integer>> map = new HashMap<>();

    /** 
     * Constructs the stats map.
     *
     */
    public Stats() {
        this.map.put(Difficult.EASY, Arrays.asList(0, 0, 0));
        this.map.put(Difficult.MEDIUM, Arrays.asList(0, 0, 0));
        this.map.put(Difficult.HARD, Arrays.asList(0, 0, 0));
    }

    /**
     * Method to get how many matches player1 won vs Computer.
     * @param d
     *          The difficult 
     * @return
     *          Number of the won matches
     */
    public int getWons(final Controller.Difficult d) {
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

    /**
     * Method to get how many matches finished draw.
     * @param d
     *          The difficult 
     * @return
     *          Number of the lost matches
     */
    public int getDraws(final Controller.Difficult d) {
        return this.getFromMap(d, DRAW_INDEX);
    }

    /**
     * Adds a won match to stats.
     * @param d the current difficult of the game
     */
    public void addWon(final Controller.Difficult d) {
        this.map.get(d).set(WON_INDEX, this.map.get(d).get(WON_INDEX) + 1);
    }

    /**
     * Adds a lost match to stats.
     * @param d the current difficult of the game
     */
    public void addLost(final Controller.Difficult d) {
        this.map.get(d).set(LOST_INDEX, this.map.get(d).get(LOST_INDEX) + 1);
    }

    /**
     * Adds a draw match to stats.
     * @param d the current difficult of the game
     */
    public void addDraw(final Controller.Difficult d) {
        this.map.get(d).set(DRAW_INDEX, this.map.get(d).get(DRAW_INDEX) + 1);
    }

    /**
     * 
     * @param d the difficult
     * @return total number of matches played vs Computer
     */
    public int getTotalMatches(final Controller.Difficult d) {
        return this.getWons(d) + this.getLosts(d) + this.getDraws(d);
    }

    /**
     * 
     * @param d the difficult
     * @return the percentage of wons
     */
    public double getWonPerc(final Controller.Difficult d) {
        return this.getWons(d) / this.getTotalMatches(d);
    }
    @Override
    public String toString() {
        return "Stats: " + this.map;
    }

    private int getFromMap(final Controller.Difficult d, final int index) {
        return this.map.get(d).get(index);
    }
}
