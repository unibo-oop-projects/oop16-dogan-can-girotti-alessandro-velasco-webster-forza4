package forzaquattro.view;

import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;


/**
 * Implementations of the menus of the game.
 *
 */
public final class MenuImpl implements Menu {

    private static final double PERC_WIDTH = 0.15;
    private static final double PERC_HEIGHT = 0.15;

//    public MenuImpl() {
//    }
    @Override
    public void showMenu() {

        JFrame frame = new JFrame("Forza4-5");
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        frame.setSize((int) (screenSize.getWidth() * PERC_WIDTH), (int) (screenSize.getHeight() * PERC_HEIGHT));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        final JPanel panel = new JPanel();
        final JButton newGame = new JButton("New Game");
        final JButton stats = new JButton("Statistics");
        final JButton exit = new JButton("Exit");
        exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                System.exit(0);
            }
        });
        panel.setLayout(new GridBagLayout());

        panel.setBorder(new TitledBorder("Game Menu")); 
        final GridBagConstraints cnst = new GridBagConstraints(); 
        cnst.gridy = 0; // 1-a riga
        cnst.insets = new Insets(3, 3, 3, 3);
        cnst.fill = GridBagConstraints.HORIZONTAL; 
        panel.add(newGame, cnst); 
        cnst.gridy++; // prossima riga
        panel.add(stats, cnst);
        cnst.gridy++;
        panel.add(exit, cnst);


        frame.setResizable(false);
        frame.getContentPane().add(panel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    @Override
    public void showNewGameMenu() {
        //TODO
    }

    @Override
    public void showStats() {
        // TODO

    }

}
