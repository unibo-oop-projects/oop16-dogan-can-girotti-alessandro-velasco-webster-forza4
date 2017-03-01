package forzaquattro.controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * 
 *
 */
public class StatsManipulator {

    private static final String STATS_FILENAME = System.getProperty("user.home") + System.getProperty("file.separator") + "forza4-5_stats.dat";

    private Stats localStats;

    /**
     * 
     * @return the stats object
     */
    public Stats getStats() {
        if (this.localStats != null) {
            System.out.println("Local stats found.");
            return this.localStats;
        }
        System.out.println("Looking at stats file " + STATS_FILENAME);

        try (ObjectInputStream os = new ObjectInputStream(new BufferedInputStream(new FileInputStream(STATS_FILENAME)))) {

            Stats s = (Stats) os.readObject();
            this.localStats = s;
            return s;

        } catch (FileNotFoundException e) {
            System.out.println("Stats file not found. Trying to create a new one...");
            Stats s = new Stats();
            this.writeNewStatsFile(s);
            this.localStats = s;
            return s;

        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return this.localStats;
    }

    /**
     * 
     * @param s the stats to write to file
     */
    public void writeStats(final Stats s) {
        try (ObjectOutputStream os = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(STATS_FILENAME)))) {
            os.writeObject(s);


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeNewStatsFile(final Stats s) {
        try {
            File f = new File(STATS_FILENAME);
            f.createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }

        try (ObjectOutputStream os = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(STATS_FILENAME)))) {
            os.writeObject(s);


        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
