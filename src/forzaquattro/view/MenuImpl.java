package forzaquattro.view;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.TitledBorder;


/**
 * Implementations of the menus of the game.
 *
 */
public final class MenuImpl implements Menu {

    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double MENU_PERC_WIDTH = 0.15;
    private static final double MENU_PERC_HEIGHT = 0.15;
    private static final double NEWGAME_PERC_WIDTH = 0.20;
    private static final double NEWGAME_PERC_HEIGHT = 0.15;
    private final JFrame menuFrame = new JFrame("Forza4-5");
    private final JFrame newGameFrame = new JFrame("Forza4-5  -  New Game");

//    public MenuImpl() {
//    }
    @Override
    public void showMenu() {
        this.menuFrame.setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        final JButton newGame = new JButton("New Game");
        final JButton stats = new JButton("Statistics");
        final JButton exit = new JButton("Exit");

        newGame.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                MenuImpl.this.menuFrame.setVisible(false);
                MenuImpl.this.showNewGameMenu();
            }
        });

        stats.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent e) {
                MenuImpl.this.showStats();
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

        this.menuFrame.setResizable(false);
        this.menuFrame.getContentPane().add(panel);

        this.menuFrame.setLocationRelativeTo(null);
        this.menuFrame.setVisible(true);
    }

    @Override
    public void showNewGameMenu() {
        this.newGameFrame.setSize((int) (screenSize.getWidth() * NEWGAME_PERC_WIDTH), (int) (screenSize.getHeight() * NEWGAME_PERC_HEIGHT));
        this.newGameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel mainPanel = new JPanel();
        final JPanel variantPanel = new JPanel();   // Forza4 or Forza5
        final JPanel vsPanel = new JPanel();        // PvsP or PvsC

        final JRadioButton forza4Button = new JRadioButton("Forza4");
        final JRadioButton forza5Button = new JRadioButton("Forza5");
        final JRadioButton playerVsPlayer = new JRadioButton("Player vs Player");
        final JRadioButton playerVsComputer = new JRadioButton("Player vs Computer");
        final ButtonGroup bgVariant = new ButtonGroup();
        final ButtonGroup bgVs = new ButtonGroup();

        bgVariant.add(forza4Button);
        bgVariant.add(forza5Button);

        bgVs.add(playerVsPlayer);
        bgVs.add(playerVsComputer);

        mainPanel.setBorder(new TitledBorder("Game Options")); 

        variantPanel.setBorder(new TitledBorder("Variant"));
        variantPanel.setLayout(new GridBagLayout());
        GridBagConstraints cnst = new GridBagConstraints(); 
        cnst.gridy = 0; // riga 1
        cnst.insets = new Insets(3, 3, 3, 3);
        cnst.fill = GridBagConstraints.HORIZONTAL; 
        variantPanel.add(forza4Button, cnst); 
        cnst.gridy++; // riga 2
        variantPanel.add(forza5Button, cnst);


        cnst = new GridBagConstraints(); 
        cnst.gridy = 0; // riga 1
        cnst.insets = new Insets(3, 3, 3, 3);
        cnst.fill = GridBagConstraints.HORIZONTAL; 
        vsPanel.add(playerVsPlayer, cnst);
        cnst.gridy++; // riga 2
        vsPanel.add(playerVsComputer, cnst);


        mainPanel.add(variantPanel);
        mainPanel.add(vsPanel);

        this.newGameFrame.getContentPane().add(mainPanel);

        this.newGameFrame.setResizable(false);
        this.newGameFrame.getContentPane().add(mainPanel);
        this.newGameFrame.setLocationRelativeTo(null);
        this.newGameFrame.setVisible(true);
    }

    @Override
    public void showStats() {
        // TODO

    }

}
