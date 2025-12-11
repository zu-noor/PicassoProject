package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

import picasso.util.HistoryEntry;

/**
 * A side panel that displays a history of evaluated expressions.
 * Allows users to favorite items and recall them by double-clicking.
 * 
 * @author Ayman Chowdhury
 */
public class HistoryPanel extends JPanel {
    private DefaultListModel<HistoryEntry> listModel;
    private JList<HistoryEntry> historyList;
    private JTextField inputField; 

    public HistoryPanel(JTextField field) {
        this.inputField = field;
        this.setLayout(new BorderLayout());
        this.setPreferredSize(new Dimension(300, 600)); // Width of 300px
        
        // Title
        JLabel title = new JLabel("  History (Double-click to loads to field)");
        this.add(title, BorderLayout.NORTH);

        // List Setup
        listModel = new DefaultListModel<>();
        historyList = new JList<>(listModel);
        
        // Feature: Double-click to put expression back in text box
        historyList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    HistoryEntry selected = historyList.getSelectedValue();
                    if (selected != null) {
                        inputField.setText(selected.getExpression());
                        
                    }
                }
            }
        });

        this.add(new JScrollPane(historyList), BorderLayout.CENTER);

        // Favorite Button
        JButton favButton = new JButton("Toggle Favorite ★");
        favButton.addActionListener(e -> toggleFavorite());
        this.add(favButton, BorderLayout.SOUTH);
    }

    /**
     * Adds an expression to the history list.
     */
    public void addExpression(String expr) {
        if (expr == null || expr.trim().isEmpty()) return;

        // Avoid duplicates at the very top
        if (!listModel.isEmpty() && listModel.get(0).getExpression().equals(expr)) {
            return;
        }

        // Add new item to the top
        listModel.add(0, new HistoryEntry(expr));
    }

    private void toggleFavorite() {
        HistoryEntry selected = historyList.getSelectedValue();
        if (selected != null) {
            selected.setFavorite(!selected.isFavorite());
            historyList.repaint(); // Redraw list to show/hide the star
        }
    }
}