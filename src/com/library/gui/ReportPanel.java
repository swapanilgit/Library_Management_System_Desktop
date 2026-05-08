package com.library.gui;

import javax.swing.*;
import java.awt.*;

public class ReportPanel extends JPanel {

    public ReportPanel() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "📊 REPORTS & ANALYTICS",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);

        JTextArea reportArea = new JTextArea();

        reportArea.setText(
                "📈 MOST POPULAR BOOKS\n\n" +
                        "1. Clean Code - 45 borrowings\n" +
                        "2. Effective Java - 32 borrowings\n\n" +

                        "👥 TOP MEMBERS\n\n" +
                        "1. Bob Wilson - 12 books\n" +
                        "2. Alice Johnson - 8 books\n"
        );

        reportArea.setEditable(false);

        add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        buttons.add(new JButton("📄 Export PDF"));
        buttons.add(new JButton("📊 Export Excel"));

        add(buttons, BorderLayout.SOUTH);
    }
}