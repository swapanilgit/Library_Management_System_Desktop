package com.library.gui;

import com.library.dao.DashboardDAO;

import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    DashboardDAO dao;

    public DashboardPanel() {

        dao = new DashboardDAO();

        setLayout(new BorderLayout());

        JPanel statsPanel = new JPanel(
                new GridLayout(1,3,15,15)
        );

        // REAL DATABASE VALUES
        statsPanel.add(
                createCard(
                        "Total Books",
                        String.valueOf(dao.getTotalBooks()),
                        Color.BLUE
                )
        );

        statsPanel.add(
                createCard(
                        "Available Books",
                        String.valueOf(dao.getAvailableBooks()),
                        Color.GREEN
                )
        );

        statsPanel.add(
                createCard(
                        "Total Members",
                        String.valueOf(dao.getTotalMembers()),
                        Color.ORANGE
                )
        );

        add(statsPanel, BorderLayout.NORTH);
    }

    private JPanel createCard(
            String title,
            String value,
            Color color
    ) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createLineBorder(color,3)
        );

        JLabel titleLabel =
                new JLabel(title,SwingConstants.CENTER);

        JLabel valueLabel =
                new JLabel(value,SwingConstants.CENTER);

        valueLabel.setFont(
                new Font("Arial",Font.BOLD,30)
        );

        valueLabel.setForeground(color);

        panel.add(titleLabel,BorderLayout.NORTH);
        panel.add(valueLabel,BorderLayout.CENTER);

        return panel;
    }
}