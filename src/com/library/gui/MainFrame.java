package com.library.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("🏛️ Library Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        UIManager.put("TabbedPane.selected", new Color(220,220,250));

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("🏠 Dashboard", new DashboardPanel());
        tabs.addTab("📚 Books", new BookPanel());
        tabs.addTab("👥 Members", new MemberPanel());
        tabs.addTab("🔄 Transactions", new TransactionPanel());
        tabs.addTab("📊 Reports", new ReportPanel());

        add(tabs);
    }
}