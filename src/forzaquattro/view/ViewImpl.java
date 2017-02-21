package forzaquattro.view;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;

public class ViewImpl implements View {
    private JFrame frame;
    private final static int F4ROW = 7;
    private final static int F4COL = 6;
    
    @Override
    public void drawTable(final int col, final int row) {
        if (row == F4ROW && col == F4COL) {
            frame = new JFrame("Forza4");
        } else {
            frame = new JFrame("Forza 5");
        }
        GridLayout grid = new GridLayout(row, col);
        final JPanel panel = new JPanel();
        panel.setLayout(grid);
        final JLabel[][] slots = new JLabel[row][col];
        //TODO add button to choose the column
        //cicle to create the grid
        for (int c = 0; c < col; c++) {
            for (int r = 0; r < row; r++) {
                slots[r][c] = new JLabel();
                slots[r][c].setHorizontalAlignment(SwingConstants.CENTER);
                slots[r][c].setBorder(new LineBorder(Color.black));
                panel.add(slots[r][c]);
            }
        }
        //settings of the frame
        frame.setContentPane(panel);
        frame.setSize(700, 600);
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
}
