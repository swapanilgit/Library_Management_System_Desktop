package com.library.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BookPanel extends JPanel {

    JTable table;

    public BookPanel() {

        setLayout(new BorderLayout(10,10));

        // ===== SEARCH PANEL =====
        JPanel searchPanel = new JPanel();

        JTextField searchField = new JTextField(20);

        JComboBox<String> combo =
                new JComboBox<>(new String[]{
                        "Title",
                        "Author",
                        "ISBN",
                        "Genre"
                });

        JButton searchBtn = new JButton("🔍 Search");

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(combo);
        searchPanel.add(searchBtn);

        add(searchPanel, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columns = {
                "ID",
                "Title",
                "Author",
                "Genre",
                "Year",
                "Available"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns,0);

        model.addRow(new Object[]{
                1,
                "Effective Java",
                "Joshua Bloch",
                "Programming",
                2018,
                "5/8"
        });

        model.addRow(new Object[]{
                2,
                "Head First Java",
                "Kathy Sierra",
                "Programming",
                2020,
                "8/10"
        });

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);

        add(pane, BorderLayout.CENTER);

        // ===== ADD BOOK FORM =====
        JPanel form = new JPanel(new GridLayout(7,2,10,10));

        form.setBorder(
                BorderFactory.createTitledBorder("➕ ADD NEW BOOK")
        );

        form.add(new JLabel("ISBN"));
        form.add(new JTextField());

        form.add(new JLabel("Title"));
        form.add(new JTextField());

        form.add(new JLabel("Author"));
        form.add(new JTextField());

        form.add(new JLabel("Genre"));
        form.add(new JTextField());

        form.add(new JLabel("Year"));
        form.add(new JTextField());

        form.add(new JLabel("Quantity"));
        form.add(new JTextField());

        form.add(new JButton("💾 Save Book"));
        form.add(new JButton("❌ Cancel"));

        add(form, BorderLayout.SOUTH);
    }
}