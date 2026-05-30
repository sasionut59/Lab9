package isp.lab9.exercise1.services;

import lombok.AllArgsConstructor;
import lombok.Data;

import javax.swing.table.AbstractTableModel;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Data
@AllArgsConstructor
public class UserPortfolio extends AbstractTableModel {
    private static String[] columns = new String[]{
            "Symbol", "Quantity", "Price per unit", "Total price"
    };

    private BigDecimal cash;
    private Map<String, Integer> shares;

    public UserPortfolio() {
        this.cash = new BigDecimal("10000");
        this.shares = new HashMap<>();
    }

    @Override
    public int getRowCount() {
        return shares.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int index) {
        return columns[index];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        String symbol = shares.keySet().toArray(new String[0])[rowIndex];
        int quantity = shares.get(symbol);

        BigDecimal price = new BigDecimal("100");
        BigDecimal total = price.multiply(new BigDecimal(quantity));

        switch (columnIndex) {
            case 0:
                return symbol;
            case 1:
                return quantity;
            case 2:
                return price;
            case 3:
                return total;
            default:
                return "";
        }
    }

    public boolean buyStock(String symbol, int quantity) {
        BigDecimal price = new BigDecimal("100");
        BigDecimal total = price.multiply(new BigDecimal(quantity));

        if (cash.compareTo(total) < 0) {
            return false;
        }

        cash = cash.subtract(total);
        shares.put(symbol, shares.getOrDefault(symbol, 0) + quantity);
        fireTableDataChanged();
        return true;
    }

    public boolean sellStock(String symbol, int quantity) {
        if (!shares.containsKey(symbol)) {
            return false;
        }

        int owned = shares.get(symbol);

        if (quantity > owned) {
            return false;
        }

        BigDecimal price = new BigDecimal("100");
        BigDecimal total = price.multiply(new BigDecimal(quantity));

        cash = cash.add(total);

        if (quantity == owned) {
            shares.remove(symbol);
        } else {
            shares.put(symbol, owned - quantity);
        }

        fireTableDataChanged();
        return true;
    }
}