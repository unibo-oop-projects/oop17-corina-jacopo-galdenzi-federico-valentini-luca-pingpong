
package src.view;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import src.model.Score;
import src.resources.ResourcesManagement;
/**
 * 
 * @author Jacopo Corina
 *
 */
public class StatisticsView extends JPanel {
    /**
     * 
     */
    private static final long serialVersionUID = 3981656308122611782L;
    private JTable table;
    private DefaultTableModel model;
    private JScrollPane scrollPane;
    /**
     * 
     */
    public StatisticsView() {
        this.setLayout(new GridLayout(1, 1));
    }
    /**
     * 
     */
    public void fillTableModel() {
        List<Score> l = ResourcesManagement.getScoreHistory();
        if (l != null) {
            List<Object[]> l2 = l.stream().map(e -> new Object[] {e.getPlayer1Name(), e.getScore1(), e.getPlayer2Name(), e.getScore2()}).collect(Collectors.toList());
            l2.iterator().forEachRemaining(e -> {
                model.addRow(e);
            });
        }
    }
    /**
     * 
     */
    public void setColumnsName() {
        model = new MyModel();
        model.addColumn(model.getColumnName(0));
        model.addColumn(model.getColumnName(1));
        model.addColumn(model.getColumnName(2));
        model.addColumn(model.getColumnName(3));
    }
    /**
     * 
     */
    public void applyFilling() {
        table = new JTable(model);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sh = (int) screen.getHeight();
        table.setRowHeight(table.getRowHeight()*sh/800);
        scrollPane = new JScrollPane(table);
        scrollPane.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED);
        //table.setFillsViewportHeight(true);
        this.add(scrollPane);
    }
    /**
     * 
     */
    public void removeTable() {
        this.remove(scrollPane);
    }
    private class MyModel extends DefaultTableModel {
        /**
         * 
         */
        private static final long serialVersionUID = -880708134290353024L;
        private String[] names = {"Player1 name", "Player1 score", "Player2 name", "Player2 score"};
        @Override
        public boolean isCellEditable(final int row, final int col) {
            return false;
        }
        @Override
        public String getColumnName(final int index) {
            return names[index];
        }
    }

}

