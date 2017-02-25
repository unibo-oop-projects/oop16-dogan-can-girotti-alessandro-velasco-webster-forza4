package forzaquattro.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class ViewImpl implements View {
    private static final String FRAMENAMEFQ = "Forza 4";
    private static final String FRAMENAMEFC = "Forza 5";
    private static final Dimension WINDOWDIMENSION = new Dimension(700, 600); 
    private static final int F4ROW = 6;
    private static final int F4COL = 7;
    private static final int F5ROW = 7;
    private static final int F5COL = 9;
    private JFrame frame;

    @Override
    public void drawTable(final int col, final int row) {
        if (row == F4ROW && col == F4COL) {
            frame = new JFrame(FRAMENAMEFQ); //forza4
        } else {
            frame = new JFrame(FRAMENAMEFC); //forza5
        }
        final JMenuBar menuBar = createMenuBar();
        GridLayout grid = new GridLayout(row + 1, col);
        final JPanel panel = new JPanel();
        panel.setLayout(grid);
        final JLabel[][] slots = new JLabel[row][col];
        final JButton[] buttons = new JButton[col];
        //cicle used to create the buttons
        for (int i = 0; i < col; i++) {
            buttons[i] = new JButton("" + (i + 1));
            buttons[i].setActionCommand("" + i);
            //TODO ActionListener
            panel.add(buttons[i]);
        }
        //cicle used to fill the grid with JLabel
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                slots[r][c] = new JLabel();
                slots[r][c].setHorizontalAlignment(SwingConstants.CENTER);
                slots[r][c].setBorder(new LineBorder(Color.black));
                panel.add(slots[r][c]);
            }
        }
        //settings of the frame
        frame.setJMenuBar(menuBar);
        frame.setContentPane(panel);
        frame.setSize(WINDOWDIMENSION);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void drawMove(final int col) {
        // TODO Auto-generated method stub
    }

    @Override
    public MatchState matchFinished() {
        // TODO Auto-generated method stub
        return null;
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar(); //menubar
        //file menu
        JMenu file = new JMenu("File");
        JMenu newGame = new JMenu("New Game");
        JMenuItem exit = new JMenuItem("Exit");
        JRadioButtonMenuItem connectFour = new JRadioButtonMenuItem("Forza 4");
        JRadioButtonMenuItem connectFive = new JRadioButtonMenuItem("Forza 5");
        ButtonGroup gameType = new ButtonGroup();
        gameType.add(connectFour);
        gameType.add(connectFive);
        newGame.add(connectFour);
        newGame.add(connectFive);
        file.add(newGame);
        file.addSeparator();
        file.add(exit);
        //Settings menu
        JMenu settings = new JMenu("Settings");
        JMenu radioButtonMenu = new JMenu("Difficulty");
        JRadioButtonMenuItem easy = new JRadioButtonMenuItem("Easy");
        JRadioButtonMenuItem normal = new JRadioButtonMenuItem("Normal");
        JRadioButtonMenuItem hard = new JRadioButtonMenuItem("Hard");
        ButtonGroup difficulty = new ButtonGroup();
        difficulty.add(easy);
        difficulty.add(normal);
        difficulty.add(hard);
        radioButtonMenu.add(easy);
        radioButtonMenu.add(normal);
        radioButtonMenu.add(hard);
        settings.add(radioButtonMenu);
        menuBar.add(file);
        menuBar.add(settings);
        exit.addActionListener(new ExitActionListener());
        connectFour.addActionListener(new ConnectFourActionListener());
        connectFive.addActionListener(new ConnectFiveActionListener());
        return menuBar;
    } 

    //ActionListener of the connect4 button
    private class ConnectFourActionListener implements ActionListener {
        public void actionPerformed(final ActionEvent e) {
            drawTable(F4COL, F4ROW);
        }
    }

    //ActionListener of the connect5 button
    private class ConnectFiveActionListener implements ActionListener {
        public void actionPerformed(final ActionEvent e) {
            drawTable(F5COL, F5ROW);
        }
    }

    //ActionListener of the Exit button
    private class ExitActionListener implements ActionListener {
        public void actionPerformed(final ActionEvent e) {
            System.exit(0);
        }
    }
}
