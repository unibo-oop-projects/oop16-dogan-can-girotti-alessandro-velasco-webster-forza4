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
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import forzaquattro.controller.Controller;
import forzaquattro.controller.ControllerImpl;
import forzaquattro.model.Board;
import forzaquattro.model.BoardState;
import forzaquattro.model.Player;
import forzaquattro.model.PlayerPiece;

public class ViewImpl implements View {
    private final Controller controller;
    private static final String FRAMENAMEFQ = "Forza 4";
    private static final String FRAMENAMEFC = "Forza 5";
    private static final Dimension WINDOWDIMENSION = new Dimension(700, 600);
    private static final int F4ROW = 6;
    private static final int F4COL = 7;
    //private static final int F5ROW = 7;
    //private static final int F5COL = 9;
    private JFrame frame;
    private JLabel[][] slots;

    /**
     * This is only to get the controller reference.
     * @param ctrl
     *          The controller to which communicate the settings of the game.
     */
    public ViewImpl(final Controller ctrl) {
        this.controller = ctrl;
    }

    @Override
    public void drawTable(final int col, final int row) {
        if (row == F4ROW && col == F4COL) {
            frame = new JFrame(FRAMENAMEFQ); // forza4
        } else {
            frame = new JFrame(FRAMENAMEFC); // forza5
        }
        GridLayout grid = new GridLayout(row + 1, col);
        final JPanel panel = new JPanel();
        panel.setLayout(grid);
        slots = new JLabel[row][col];
        final JButton[] buttons = new JButton[col];
        // cicle used to create the buttons
        for (int i = 0; i < col; i++) {
            buttons[i] = new JButton("" + (i + 1));
            buttons[i].setActionCommand("" + i);
            //Buttons ActionListener
            buttons[i].addActionListener(new ActionListener() {

                public void actionPerformed(final ActionEvent e) {
                    int choosenCol = Integer.parseInt(e.getActionCommand());
                    controller.newMove(choosenCol); // check if there is a free space
                }
            });

            panel.add(buttons[i]);
        }
        // cicle used to fill the grid with JLabel
        for (int r = 0; r < row; r++) {
            for (int c = 0; c < col; c++) {
                slots[r][c] = new JLabel();
                slots[r][c].setHorizontalAlignment(SwingConstants.CENTER);
                slots[r][c].setBorder(new LineBorder(Color.black));
                slots[r][c].setOpaque(true);
                slots[r][c].setBackground(Color.WHITE);
                panel.add(slots[r][c]);
            }
        }
        // settings of the frame
        frame.setContentPane(panel);
        frame.setSize(WINDOWDIMENSION);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void drawMove(final int col, final int row) {
        if (this.controller.getCurrentPlayer() == PlayerPiece.RED) {
            slots[row][col].setBackground(Color.RED); // change the background color of the selected label
        } else {
            slots[row][col].setBackground(Color.YELLOW); // change the background color of the selected label
        }
    }

    @Override
    public MatchState matchFinished() {
        // TODO Auto-generated method stub
        return null;
    }

}
