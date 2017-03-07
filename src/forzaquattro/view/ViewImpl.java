package forzaquattro.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import forzaquattro.controller.Controller;
import forzaquattro.model.PlayerPiece;

/**
 * Implements the View interface.
 * 
 * The View is used to show the GUI to the user.
 *
 */
public class ViewImpl implements View {
    private final Controller controller;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double WIDTH_PERC = 0.5;
    private static final double HEIGHT_PERC = 0.8;
    private static final String FRAME_NAME_FQ = "Forza 4";
    private static final String FRAME_NAME_FC = "Forza 5";
    private static final String FRAME_NAME_VIV = "Forza 4 Viviani";
    private static final int F4ROW = 6;
    private static final int F4COL = 7;
    private static final int F5ROW = 7;
    private static final int F5COL = 9;
    private static final int F4VIVR = 8;
    private static final int F4VIVC = 8;
    private PlayerPiece currentPlayer; //the red player always start the match
    private int nOfTotMove; //number of Totmove 
    private int nOfRedMove; //number of redMove
    private int nOfYellowMove; // number of YellowMove

    private MenuManager menu;
    private JFrame frame;
    private JLabel[][] slots;
    private JTextField playerTurnField;
    private JTextField whosNextField;
    private JTextField totMoveDoneField;
    private JTextField redTotMoveDoneField;
    private JTextField yellowTotMoveDoneField;

    /**
     * This is only to get the controller reference.
     * @param ctrl
     *          The controller to which communicate the settings of the game.
     */
    public ViewImpl(final Controller ctrl) {
        this.controller = ctrl;
        this.setMenu((new MenuManagerImpl(ctrl)));
    }

    @Override
    public void drawTable(final int col, final int row) {
        try {
            if (row == F4ROW && col == F4COL) {
                this.frame = new JFrame(FRAME_NAME_FQ); // forza4
            } else if (row == F5ROW && col == F5COL) {
                this.frame = new JFrame(FRAME_NAME_FC); // forza5
            } else if (row == F4VIVR && col == F4VIVC) {
                this.frame = new JFrame(FRAME_NAME_VIV); // forza4 viviani
            }
        } catch (NullPointerException e) {
            e.getMessage();
        }
        GridLayout grid = new GridLayout(row + 1, col);
        final JPanel panel = new JPanel();
        panel.setLayout(grid);

        final JPanel statPanel = new JPanel();
        statPanel.setLayout(new BoxLayout(statPanel, BoxLayout.LINE_AXIS));

        playerTurnField = new JTextField("Tocca al giocatore: ");
        playerTurnField.setEditable(false);
        statPanel.add(playerTurnField); //add the textfield to the panel

        this.currentPlayer = PlayerPiece.RED; //the red player always start the game
        whosNextField = new JTextField("" + this.currentPlayer);
        whosNextField.setEditable(false);
        whosNextField.setBackground(Color.RED); //the red player always start the game
        statPanel.add(whosNextField);

        final JPanel numberOfMovePanel = new JPanel();
        numberOfMovePanel.setLayout(new BoxLayout(numberOfMovePanel, BoxLayout.Y_AXIS));
        this.nOfTotMove = 0;
        totMoveDoneField = new JTextField("Numero di mosse eseguite in totale: " + this.nOfTotMove);
        totMoveDoneField.setEditable(false);
        this.nOfRedMove = 0;
        redTotMoveDoneField = new JTextField("Numero di mosse eseguite dal giocatore RED: " + this.nOfRedMove);
        redTotMoveDoneField.setEditable(false);
        this.nOfYellowMove = 0;
        yellowTotMoveDoneField = new JTextField("Numero di mosse eseguite dal giocatore YELLOW: " + this.nOfYellowMove);
        yellowTotMoveDoneField.setEditable(false);
        numberOfMovePanel.add(redTotMoveDoneField);
        numberOfMovePanel.add(yellowTotMoveDoneField);
        numberOfMovePanel.add(totMoveDoneField);

        statPanel.add(numberOfMovePanel);

        slots = new JLabel[row][col];
        final JButton[] buttons = new JButton[col];
        // cycle used to create the buttons
        for (int i = 0; i < col; i++) {
            buttons[i] = new JButton("" + (i + 1));
            buttons[i].setActionCommand("" + i);

            //Buttons ActionListener
            buttons[i].addActionListener(new ActionListener() {
                public void actionPerformed(final ActionEvent e) {
                    int choosenCol = Integer.parseInt(e.getActionCommand());
                    controller.newMove(choosenCol); // communicate the move to the controller
                }
            });

            panel.add(buttons[i]);
        }
        // cycle used to fill the grid with JLabel
        for (int r = row - 1; r >= 0; r--) {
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
        this.frame.getContentPane().add(panel);
        this.frame.getContentPane().add(statPanel, BorderLayout.SOUTH);
        this.frame.setSize((int) (screenSize.getWidth() * WIDTH_PERC), (int) (screenSize.getHeight() * HEIGHT_PERC));
        this.frame.setVisible(true);
        this.frame.setLocationRelativeTo(null);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void drawMove(final int col, final int row) {
        if (this.currentPlayer == PlayerPiece.RED) {
            slots[row][col].setBackground(Color.RED); // change the background color of the selected label
            updateTextField();
            changeCurrentPlayer();
            this.whosNextField.setText("" + this.currentPlayer);
            this.whosNextField.setBackground(Color.YELLOW);
        } else {
            slots[row][col].setBackground(Color.YELLOW); // change the background color of the selected label
            updateTextField();
            changeCurrentPlayer();
            this.whosNextField.setText("" + this.currentPlayer);
            this.whosNextField.setBackground(Color.RED);
        }
    }

    @Override
    public void matchFinished() {
        final JOptionPane option = new JOptionPane("Partita terminata, iniziare una nuova partita?", JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
        changeCurrentPlayer(); //the previous player has won
        final JDialog dialog = option.createDialog(this.frame, "Game Over - Il vincitore e' il giocatore: " + this.currentPlayer);
        dialog.pack(); // set the dialog panel to the minimum size
        dialog.setVisible(true);
        try {
            int n = ((Integer) option.getValue());
            if (n == JOptionPane.YES_OPTION) {
                this.frame.dispose(); // close the frame of the ended game
                this.getMenu().showNewGameMenu(); // show the newGameMenu
            } else if (n == JOptionPane.NO_OPTION) {
                System.out.println("Exit Forza4 application..");
                System.exit(0); //close the game
            } 
        } catch (NullPointerException e) { // if the dialog panel is closed
            e.getMessage();
            System.out.println("" + e);
            matchFinished(); 
        }
    }

    private void updateTextField() {
        if (this.currentPlayer == PlayerPiece.RED) {
            this.nOfRedMove += 1;
            this.redTotMoveDoneField.setText("Numero di mosse eseguite dal giocatore RED: " + this.nOfRedMove);
        } else {
            this.nOfYellowMove += 1;
            this.yellowTotMoveDoneField.setText("Numero di mosse eseguite dal giocatore YELLOW: " + this.nOfYellowMove);
        }
        this.nOfTotMove = this.nOfRedMove + this.nOfYellowMove;
        this.totMoveDoneField.setText("Numero di mosse eseguite in totale: " + this.nOfTotMove);
    }

    @Override
    public MenuManager getMenu() {
        return this.menu;
    }

    @Override
    public void setMenu(final MenuManager menu) {
        this.menu = menu;
    }

    @Override
    public void showWrongMoveMessage() {
        JOptionPane.showMessageDialog(this.frame, "La colonna selezionata è piena. Selezionare un'altra colonna.", "Warning Message", JOptionPane.WARNING_MESSAGE);
    }

    private void changeCurrentPlayer() {
        if (this.currentPlayer == PlayerPiece.RED) {
            this.currentPlayer = PlayerPiece.YELLOW;
        } else {
            this.currentPlayer = PlayerPiece.RED;
        }
    }
}
