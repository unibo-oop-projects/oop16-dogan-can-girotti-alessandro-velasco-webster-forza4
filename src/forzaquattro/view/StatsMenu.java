package forzaquattro.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.WindowConstants;
import javax.swing.border.TitledBorder;
import javax.swing.table.AbstractTableModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import javax.swing.table.TableModel;

import forzaquattro.controller.Controller;
import forzaquattro.controller.Controller.Difficult;
import forzaquattro.controller.Stats;
import forzaquattro.controller.StatsManager;
import forzaquattro.model.GameType;
import forzaquattro.model.GameVariant;

/**
 * 
 *
 */
public class StatsMenu implements Menu {

    private static final double MENU_PERC_WIDTH = 0.3;
    private static final double MENU_PERC_HEIGHT = 0.8;
    private final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    private Optional<JFrame> frame;
    private StatsManager sm;

    /**
     * Constructor for the Stats Menu.
     * Initializes the frame 
     * @param m
     *          reference to Main Menu to be able to navigate through the other menus
     */
    

    /**
     * 
     * @param c
     */
    public StatsMenu(final Controller c, final MenuManager m) {
        this.sm = c.getStatsManager();

        System.out.println("Creating StatsMenu..."); // log for testing
        this.frame = Optional.of(new JFrame("Forza4-5  -  Statistics"));
        this.frame.get().setSize((int) (screenSize.getWidth() * MENU_PERC_WIDTH), (int) (screenSize.getHeight() * MENU_PERC_HEIGHT));
        this.frame.get().setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Stats s = sm.getStats();
        JPanel mainPanel = new JPanel(new GridLayout(2, 1));
        JPanel panelPvsC = new JPanel(new GridLayout(4, 1));
        JPanel panelPvsP = new JPanel(new GridLayout(4, 1));
        panelPvsC.setBorder(new TitledBorder("Player vs Computer"));
        panelPvsP.setBorder(new TitledBorder("Player vs Player"));

        List<List<StatLine>> variants = new ArrayList<>();

        for(GameVariant v: GameVariant.values()) {

            List<StatLine> lines = new ArrayList<>();
            for(Difficult d: Controller.Difficult.values()) {
                lines.add(new StatLine(d.toString(), s.getWons(v, GameType.PvsC, d), 
                                s.getLosts(v, GameType.PvsC, d), s.getDraws(v, GameType.PvsC, d), s.getWonPerc(v, GameType.PvsC, d)));
            }

            StatsTableModel tableModel = new StatsTableModel(lines);
            JTable tablePvsC1 = new JTable(tableModel);
            JScrollPane scrc1 = new JScrollPane(tablePvsC1);
            scrc1.setBorder(new TitledBorder(v.toString())); 
            panelPvsC.add(scrc1);

        }

        mainPanel.add(panelPvsC);
        mainPanel.add(panelPvsP);

        this.frame.get().getContentPane().add(mainPanel, BorderLayout.CENTER);
        this.frame.get().setResizable(true);
        this.frame.get().setLocationRelativeTo(null);
        this.frame.get().setDefaultCloseOperation(WindowConstants.HIDE_ON_CLOSE);

    }

    public class StatLine {
        private String difficult;
        private int wons;
        private int losts;
        private int draws;
        private double perc;
        
        public StatLine(String difficult, int wons, int losts, int draws, double perc) {
            this.difficult = difficult;
            this.wons = wons;
            this.losts = losts;
            this.draws = draws;
            this.perc = perc;
        }
        
        public String getDifficult() { return this.difficult; }
        public int getWons() { return this.wons; }
        public int getLosts() { return this.losts; }
        public int getDraws() { return this.draws; }
        public double getPerc() { return this.perc; }
    }
    
    public class StatsTableModel extends AbstractTableModel {

        private List<StatLine> values;

        public StatsTableModel(List<StatLine> list) {
            this.values = list;
        }
        @Override
        public int getRowCount() {
            return 3;
        }

        @Override
        public int getColumnCount() {
            return 5;
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            
            StatLine s = this.values.get(rowIndex);
            
            switch (columnIndex) {
            case 0:
                return s.getDifficult();
            case 1:
                return s.getWons();
            case 2:
                return s.getLosts();
            case 3: 
                return s.draws;
            case 4:
                return s.getPerc();
            }
           return 0;
        }

        public String getColumnName(int column) {
            switch (column) {
                case 0: return "Difficult";
                case 1: return "Won";
                case 2: return "Lost";
                case 3: return "Draw";
                case 4: return "Won %";
            }

            return "";
        }

        public Class getColumnClass(int column) {
            switch (column) {
                case 0: return String.class;
                case 1: return Integer.class;
                case 2: return Integer.class;   
                case 3: return Double.class;   
            }

            return Object.class;
        }
    }

    private JPanel flowBoxed(JComponent jc){
        JPanel jp = new JPanel(new FlowLayout());
        jp.add(jc);
        return jp;
    }

    @Override
    public void show() {
        if (this.frame.isPresent()) { // If menu is already created show it and don't repeat instructions
            this.frame.get().setVisible(true);
            System.out.println("Showing StatsMenu..."); // log for testing
            return;
        }
    }
}
