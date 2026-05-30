package isp.lab9.exercise1.ui;

import javax.swing.*;
import java.awt.*;

public class PortfolioJPanel extends JPanel {

    public PortfolioJPanel(StockMarketJFrame mainFrame) {

        setLayout(new BorderLayout());

        JTable table = new JTable(mainFrame.getPortfolio());

        add(new JScrollPane(table), BorderLayout.CENTER);

        JLabel cashLabel = new JLabel(
                "Available funds: " + mainFrame.getPortfolio().getCash()
        );

        add(cashLabel, BorderLayout.SOUTH);
    }
}
