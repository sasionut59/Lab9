package isp.lab9.exercise1.ui;

import javax.swing.*;
import java.awt.*;

public class SellJPanel extends JPanel {
    private StockMarketJFrame mainFrame;

    public SellJPanel(StockMarketJFrame mainFrame) {
        this.mainFrame = mainFrame;
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(6, 2));

        JLabel availableFundsLabel = new JLabel("Available funds:");
        JTextField availableFundsTextField =
                new JTextField(mainFrame.getPortfolio().getCash().toString());
        availableFundsTextField.setEditable(false);

        JLabel symbolLabel = new JLabel("Symbol:");
        JComboBox<String> symbolComboBox = new JComboBox<>(
                mainFrame.getPortfolio().getShares().keySet().toArray(new String[0])
        );

        JLabel quantityLabel = new JLabel("Quantity:");
        JTextField quantityTextField = new JTextField();

        JButton sellButton = new JButton("Sell");

        sellButton.addActionListener(e -> {
            try {
                String symbol = (String) symbolComboBox.getSelectedItem();
                int quantity = Integer.parseInt(quantityTextField.getText());

                boolean success = mainFrame.getPortfolio().sellStock(symbol, quantity);

                if (success) {
                    JOptionPane.showMessageDialog(this, "Stock sold successfully!");
                    availableFundsTextField.setText(mainFrame.getPortfolio().getCash().toString());
                } else {
                    JOptionPane.showMessageDialog(this, "You do not own enough stocks!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity!");
            }
        });

        add(availableFundsLabel);
        add(availableFundsTextField);
        add(symbolLabel);
        add(symbolComboBox);
        add(quantityLabel);
        add(quantityTextField);
        add(new JPanel());
        add(sellButton);
    }
}