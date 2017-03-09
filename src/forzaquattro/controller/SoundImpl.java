package forzaquattro.controller;

import java.applet.Applet;
import java.applet.AudioClip;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

/**
 * A simple implementation of the Sound interface. 
 * With this class the controller can play short sounds on each move and at the end.
 *
 */
public class SoundImpl implements Sound {

    private static final String DIR = "sounds/";
    private static final List<String> SONGNAMES = Arrays.asList("move1.wav", "move2.wav", "finish.wav");
    private final Map<Song, String> audioNames = new HashMap<>();
    private final Map<Song, AudioClip> songs = new HashMap<>();

    /**
     * Initializes variables.
     */
    public SoundImpl() {

        this.audioNames.put(Song.MOVE1, SONGNAMES.get(0));
        this.audioNames.put(Song.MOVE2, SONGNAMES.get(1));
        this.audioNames.put(Song.FINISH, SONGNAMES.get(2));

        for (Entry<Song, String> s: this.audioNames.entrySet()) {
            URL u = this.getClass().getClassLoader().getResource(DIR + s.getValue());
            this.songs.put(s.getKey(), Applet.newAudioClip(u));
        }
    }

    @Override
    public void play(final Song s) {
        this.songs.get(s).play();
    }
}
