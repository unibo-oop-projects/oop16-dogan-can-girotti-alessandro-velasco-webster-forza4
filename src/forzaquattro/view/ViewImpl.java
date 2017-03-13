package forzaquattro.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

import forzaquattro.controller.Controller;
import forzaquattro.model.Move;
import forzaquattro.utils.Pair;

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
    private Player currentPlayer; //the red player always start the match
    private Player possibleWinner;
    private int nOfTotMove; //number of totMove 
    private int lastRedMove = 0; //last redMove
    private int lastYellowMove = 0; // last yellowMove
    private boolean playerTurn = true;

    private MenuManager menu;
    private JFrame frame;
    private JLabel[][] slots;
    private JTextField playerTurnField;
    private JLabel whosNextField;
    private JTextField totMoveDoneField;
    private JTextField redMoveDoneField;
    private JTextField yellowMoveDoneField;

    //The image URL and declarations
    private final URL winnerURL = ViewImpl.class.getResource("/images/winner.png");
    private final URL redURL = ViewImpl.class.getResource("/images/red.png");
    private final URL yellowURL = ViewImpl.class.getResource("/images/yellow.png");
    private final ImageIcon winner = new ImageIcon(winnerURL);
    private final ImageIcon red = new ImageIcon(redURL);
    private final ImageIcon yellow = new ImageIcon(yellowURL);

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
        GridLayout grid = new GridLayout(row, col);
        final JPanel panel = new JPanel();
        panel.setLayout(grid);

        final JPanel statPanel = new JPanel();
        statPanel.setLayout(new BoxLayout(statPanel, BoxLayout.LINE_AXIS));

        playerTurnField = new JTextField("Tocca al giocatore: ");
        playerTurnField.setEditable(false);
        statPanel.add(playerTurnField); //add the textfield to the panel

        this.currentPlayer = Player.PLAYER1; //the red player always start the game
        whosNextField = new JLabel("" + this.currentPlayer);
        //whosNextField.setEditable(false);
        whosNextField.setOpaque(true);
        whosNextField.setBackground(Color.RED); //the red player always start the game
        statPanel.add(whosNextField);

        final JPanel numberOfMovePanel = new JPanel();
        numberOfMovePanel.setLayout(new BoxLayout(numberOfMovePanel, BoxLayout.Y_AXIS));
        this.nOfTotMove = 0;
        totMoveDoneField = new JTextField("Numero di mosse eseguite in totale: " + this.nOfTotMove);
        totMoveDoneField.setEditable(false);
        redMoveDoneField = new JTextField("Il giocatore 1 deve ancora fare la prima mossa.");
        redMoveDoneField.setEditable(false);
        yellowMoveDoneField = new JTextField("Il giocatore 2 deve ancora fare la prima mossa.");
        yellowMoveDoneField.setEditable(false);
        numberOfMovePanel.add(redMoveDoneField);
        numberOfMovePanel.add(yellowMoveDoneField);
        numberOfMovePanel.add(totMoveDoneField);

        statPanel.add(numberOfMovePanel);

        slots = new JLabel[row][col];
        /*final JButton[] buttons = new JButton[col];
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
        }*/
        // cycle used to fill the grid with JLabel
        for (int r = row - 1; r >= 0; r--) {
            for (int c = 0; c < col; c++) {
                slots[r][c] = new JLabel();
                slots[r][c].setHorizontalAlignment(SwingConstants.CENTER);
                slots[r][c].setBorder(new LineBorder(Color.black));
                slots[r][c].setOpaque(true);
                slots[r][c].setBackground(Color.WHITE);
                final int choosenCol = c; //the choosenColumn
                slots[r][c].addMouseListener(new MouseAdapter() { // JLabel mouse listener
                    public void mouseClicked(final MouseEvent e) {
                        if (playerTurn) {
                            System.out.print("\n Colonna scelta: " + choosenCol);
                            controller.newMove(choosenCol); // communicate the newMove to the controller
                        }
                    }
                });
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
        if (this.currentPlayer == Player.PLAYER1) {
            slots[row][col].setIcon(red);
            updateTextField(col);
            this.possibleWinner = this.currentPlayer;
            changeCurrentPlayer();
            this.whosNextField.setText("" + this.currentPlayer);
            this.whosNextField.setBackground(Color.YELLOW);
            this.playerTurn = true; //TODO
        } else {
            slots[row][col].setIcon(yellow);
            updateTextField(col);
            this.possibleWinner = this.currentPlayer;
            changeCurrentPlayer();
            this.whosNextField.setText("" + this.currentPlayer);
            this.whosNextField.setBackground(Color.RED);
            this.playerTurn = true; //TODO
        }
    }

    @Override
    public void matchFinished(final boolean isDraw) {
        final JOptionPane option = new JOptionPane("Partita terminata, iniziare una nuova partita?", JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION);
        final JDialog dialog;
        if (!isDraw) {
            dialog = option.createDialog(this.frame, "Game Over - Il vincitore e' il giocatore: " + this.possibleWinner);
            this.playerTurnField.setText("Il vincitore e' il giocatore: ");
            this.whosNextField.setText("" + this.possibleWinner);
            checkWhoWon(this.possibleWinner);
        } else {
            dialog = option.createDialog(this.frame, "Game Over - La partita e' finita in parita'");
            this.playerTurnField.setText("La partita è finita in parita'");
            this.whosNextField.setText("");
        }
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
            matchFinished(isDraw); 
        }
    }

    private void updateTextField(final int col) {
        if (this.currentPlayer == Player.PLAYER1) {
            this.lastRedMove = col + 1;
            this.redMoveDoneField.setText("L'ultima mossa fatta dal giocatore 1 e' sulla colonna: " + this.lastRedMove);
        } else {
            this.lastYellowMove = col + 1;
            this.yellowMoveDoneField.setText("L'ultima mossa fatta dal giocatore 2 e' sulla colonna: " + this.lastYellowMove);
        }
        this.nOfTotMove += 1;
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
        JOptionPane.showMessageDialog(this.frame, "Mossa non valida. La colonna selezionata potrebbe essere gia' piena.", "Warning Message", JOptionPane.WARNING_MESSAGE);
    }

    private void changeCurrentPlayer() {
        if (this.currentPlayer == Player.PLAYER1) {
            this.currentPlayer = Player.PLAYER2;
        } else {
            this.currentPlayer = Player.PLAYER1;
        }
    }

    private void checkWhoWon(final Player player) {
        if (player == Player.PLAYER1) {
            this.whosNextField.setBackground(Color.RED);
        } else {
            this.whosNextField.setBackground(Color.YELLOW);
        }
    }

    @Override
    public void computerTurn() {
        this.playerTurn = false;
    }

    @Override
    public void showWinningPieces(final List<Pair<Integer, Integer>> winningSequence) {
            for (Pair<Integer, Integer> p: winningSequence) {
                int row = p.getX();
                int col = p.getY();
                slots[row][col].setIcon(winner);
        }
    }
}
