package forzaquattro.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Optional;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;

import forzaquattro.controller.Controller;
import forzaquattro.controller.Stats;
import forzaquattro.controller.Controller.Difficult;
import forzaquattro.model.GameType;


/**
 * Implementations of the menus of the game.
 *
 */
public final class MenuImpl implements Menu {

    private static final String STATS_FILENAME = System.getProperty("user.home") + System.getProperty("file.separator") + "forza4-5_stats.dat";
    private static final double MENU_PERC_WIDTH = 0.2;
    private static final double MENU_PERC_HEIGHT = 0.2;
    private static final double NEWGAME_PERC_WIDTH = 0.25;
    private static final double NEWGAME_PERC_HEIGHT = 0.25;
    private static final int PVSC_MNEMONIC = 1;
//    private static final int PVSP_MNEMONIC = 2;
    private static final int FORZA4_MNEMONIC = 4;
    private static final int FORZA5_MNEMONIC = 5;
    private static final int EASY_MNEMONIC = 6;
    private static final int MEDIUM_MNEMONIC = 7;
//    private static final int HARD_MNEMONIC = 8;
    private final Controller controller;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> menuFrame;
    private Optional<JFrame> newGameFrame;

    /**
     * This is only to get the controller reference.
     * @param c
     *          The controller to which communicate the settings of the game.
     */
    public MenuImpl(final Controller c) {
        this.menuFrame = Optional.ofNullable(null);
        this.newGameFrame = Optional.ofNullable(null);
        this.controller = c;
    }
    @Override
    public void showMenu() {
        if (this.menuFrame.isPresent()) { // If menu is already created show it and don't repeat instructions
            this.menuFrame.get().setVisible(true);
            System.out.println("Menu already created, showing..."); // log for testing
            return;
        }
        System.out.println("Creating menu..."); // log for testing
        this.menuFrame = Optional.of(new JFrame("Forza4-5"));
        this.menuFrame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.menuFrame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        final JButton newGame = new JButton("New Game");
        final JButton stats = new JButton("Statistics");
        final JButton exit = new JButton("Exit");

        newGame.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                MenuImpl.this.menuFrame.get().setVisible(false);
                MenuImpl.this.showNewGameMenu();
            }
        });

        stats.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                // Disattivato per evitare creazioni di file inutili (testing)
//                MenuImpl.this.showStats();
            }
        });

        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.exit(0);
            }
        });

        panel.setLayout(new GridBagLayout());
        panel.setBorder(new TitledBorder("Game Menu")); 
        final GridBagConstraints cnst = new GridBagConstraints(); 
        cnst.gridy = 0; // riga 1
        cnst.insets = new Insets(3, 3, 3, 3);
        cnst.fill = GridBagConstraints.HORIZONTAL; 
        panel.add(newGame, cnst); 
        cnst.gridy++; // riga 2
        panel.add(stats, cnst);
        cnst.gridy++; // riga 3
        panel.add(exit, cnst);

        this.menuFrame.get().setResizable(false);
        this.menuFrame.get().getContentPane().add(panel);

        this.menuFrame.get().setLocationRelativeTo(null);
        this.menuFrame.get().setVisible(true);
    }

    @Override
    public void showNewGameMenu() {
        if (this.newGameFrame.isPresent()) {
            this.newGameFrame.get().setVisible(true);
            System.out.println("New Game menu already created, showing..."); // log for testing
            return;
        }
        System.out.println("Creating New Game menu...");
        this.newGameFrame = Optional.of(new JFrame("Forza4-5  -  New Game"));
        this.newGameFrame.get().setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH), 
                        (int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.newGameFrame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel mainPanel = new JPanel();
        final JPanel variantPanel = new JPanel();   // Forza4 or Forza5
        final JPanel vsPanel = new JPanel();        // PvsP or PvsC
        final JPanel difficultPanel = new JPanel(); // Easy, Medium or Hard

        final JButton startButton = new JButton("Start Game");
        final JRadioButton forza4Button = new JRadioButton("Forza 4");
        forza4Button.setMnemonic(FORZA4_MNEMONIC);
        final JRadioButton forza5Button = new JRadioButton("Forza 5");
        forza5Button.setMnemonic(FORZA5_MNEMONIC);
        final JRadioButton playerVsComputer = new JRadioButton("Player vs Computer");
        final JRadioButton playerVsPlayer = new JRadioButton("Player vs Player");
        final JRadioButton easyButton = new JRadioButton("EASY");
        final JRadioButton mediumButton = new JRadioButton("MEDIUM");
        final JRadioButton hardButton = new JRadioButton("HARD");
        final ButtonGroup bgVariant = new ButtonGroup();
        final ButtonGroup bgVs = new ButtonGroup();
        final ButtonGroup bgDiffucult = new ButtonGroup();

        bgVariant.add(forza4Button);
        bgVariant.add(forza5Button);

        bgVs.add(playerVsPlayer);
        bgVs.add(playerVsComputer);

        bgDiffucult.add(easyButton);
        bgDiffucult.add(mediumButton);
        bgDiffucult.add(hardButton);

        mainPanel.setBorder(new TitledBorder("Game Options")); 
        mainPanel.setLayout(new BorderLayout());

        variantPanel.setBorder(new TitledBorder("Variant"));
        variantPanel.setLayout(new GridBagLayout());
        vsPanel.setBorder(new TitledBorder("VS"));
        vsPanel.setLayout(new GridBagLayout());
        difficultPanel.setBorder(new TitledBorder("Difficult"));
        difficultPanel.setLayout(new GridBagLayout());

        final GridBagConstraints cnst = new GridBagConstraints(); 
        cnst.gridy = 0; // riga 1
        cnst.insets = new Insets(3, 3, 3, 3);
        cnst.fill = GridBagConstraints.HORIZONTAL; 
        variantPanel.add(forza4Button, cnst); 
        vsPanel.add(playerVsComputer, cnst);
        difficultPanel.add(easyButton, cnst);
        cnst.gridy++; // riga 2
        variantPanel.add(forza5Button, cnst);
        vsPanel.add(playerVsPlayer, cnst);
        difficultPanel.add(mediumButton, cnst);
        cnst.gridy++; // riga 3
        difficultPanel.add(hardButton, cnst);

        mainPanel.add(variantPanel, BorderLayout.WEST);
        mainPanel.add(vsPanel, BorderLayout.CENTER);
        mainPanel.add(difficultPanel, BorderLayout.EAST);
        mainPanel.add(startButton, BorderLayout.SOUTH);

        forza4Button.setSelected(true);     // Default config: forza4, Player vs Computer, difficult Hard
        playerVsComputer.setSelected(true);
        hardButton.setSelected(true);


        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                int variant = bgVariant.getSelection().getMnemonic();
                GameType gt = bgVs.getSelection().getMnemonic() == PVSC_MNEMONIC ? GameType.PvsC : GameType.PvsP;

                int dMnem = bgDiffucult.getSelection().getMnemonic();
                Controller.Difficult d = dMnem == EASY_MNEMONIC ? Difficult.EASY : dMnem == MEDIUM_MNEMONIC ? Difficult.MEDIUM : Difficult.HARD;

                MenuImpl.this.newGameFrame.get().setVisible(false);
                MenuImpl.this.controller.setSettings(variant, gt, d);
            }
        });
        this.newGameFrame.get().getContentPane().add(mainPanel);

        this.newGameFrame.get().setResizable(false);
        this.newGameFrame.get().getContentPane().add(mainPanel);
        this.newGameFrame.get().setLocationRelativeTo(null);
        this.newGameFrame.get().setVisible(true);
    }

    @Override
    public void showStats() {
        this.getStats();

    }

    private Stats getStats() {

        System.out.println("Looking at stats file " + STATS_FILENAME);

        try (ObjectInputStream os = new ObjectInputStream(new BufferedInputStream(new FileInputStream(STATS_FILENAME)))) {

            Stats s = (Stats) os.readObject();
            System.out.println(s);
            return s;

        } catch (FileNotFoundException e) {
            System.out.println("Stats file not found. Trying to create a new one...");
            try {
                File f = new File(STATS_FILENAME);
                f.createNewFile();
            } catch (IOException e2) {
                e2.printStackTrace();
            }

            try (ObjectOutputStream os2 = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(STATS_FILENAME)))) {
                Stats s = new Stats();
                os2.writeObject(s);
                return s;

            } catch (FileNotFoundException e2) {
                e.printStackTrace();
            } catch (IOException e2) {
                e.printStackTrace();
            }

            this.showStats();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        // if arrived here no object was read and nope was written
        return new Stats();
    }
}
