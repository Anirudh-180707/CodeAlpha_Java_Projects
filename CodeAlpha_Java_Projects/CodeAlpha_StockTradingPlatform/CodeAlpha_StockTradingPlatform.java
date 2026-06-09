import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CodeAlpha_StockTradingPlatform extends JFrame {

    private JTextArea outputArea;

    private CodeAlpha_User user;

    private ArrayList<CodeAlpha_Stock> market;

    public CodeAlpha_StockTradingPlatform() {

        user =
                new CodeAlpha_User(
                        "Investor",
                        100000);

        market =
                new ArrayList<>();

        market.add(
                new CodeAlpha_Stock(
                        "TCS",
                        "Tata Consultancy Services",
                        3800));

        market.add(
                new CodeAlpha_Stock(
                        "INFY",
                        "Infosys",
                        1600));

        market.add(
                new CodeAlpha_Stock(
                        "RELIANCE",
                        "Reliance Industries",
                        2900));

        market.add(
                new CodeAlpha_Stock(
                        "HDFCBANK",
                        "HDFC Bank",
                        1700));

        setTitle("CodeAlpha Stock Trading Platform");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel buttonPanel =
                new JPanel();

        JButton marketBtn =
                new JButton("Market Data");

        JButton buyBtn =
                new JButton("Buy Stock");

        JButton sellBtn =
                new JButton("Sell Stock");

        JButton portfolioBtn =
                new JButton("Portfolio");

        JButton historyBtn =
                new JButton("Transactions");

        JButton saveBtn =
                new JButton("Save");

        buttonPanel.add(marketBtn);
        buttonPanel.add(buyBtn);
        buttonPanel.add(sellBtn);
        buttonPanel.add(portfolioBtn);
        buttonPanel.add(historyBtn);
        buttonPanel.add(saveBtn);

        add(buttonPanel,
                BorderLayout.NORTH);

        outputArea =
                new JTextArea();

        outputArea.setEditable(false);

        add(new JScrollPane(outputArea),
                BorderLayout.CENTER);

        marketBtn.addActionListener(e -> showMarket());

        buyBtn.addActionListener(e -> buyStock());

        sellBtn.addActionListener(e -> sellStock());

        portfolioBtn.addActionListener(e -> showPortfolio());

        historyBtn.addActionListener(e -> showTransactions());

        saveBtn.addActionListener(e -> {

            CodeAlpha_PortfolioManager
                    .savePortfolio(user);

            JOptionPane.showMessageDialog(
                    this,
                    "Portfolio Saved Successfully!");
        });

        setVisible(true);
    }

    private void showMarket() {

        outputArea.setText("");

        for (CodeAlpha_Stock s : market) {

            outputArea.append(
                    s.getSymbol()
                            + " | "
                            + s.getCompanyName()
                            + " | ₹"
                            + s.getPrice()
                            + "\n");
        }
    }

    private void buyStock() {

        String symbol =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Stock Symbol:");

        String qtyText =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Quantity:");

        int qty =
                Integer.parseInt(qtyText);

        for (CodeAlpha_Stock stock : market) {

            if (stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                user.buyStock(stock, qty);

                JOptionPane.showMessageDialog(
                        this,
                        "Stock Purchased!");

                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Stock Not Found!");
    }

    private void sellStock() {

        String symbol =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Stock Symbol:");

        String qtyText =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Quantity:");

        int qty =
                Integer.parseInt(qtyText);

        for (CodeAlpha_Stock stock : market) {

            if (stock.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                if (user.sellStock(stock, qty)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Stock Sold!");

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Not Enough Shares!");
                }

                return;
            }
        }
    }

    private void showPortfolio() {

        outputArea.setText(
                "Balance : ₹"
                        + user.getBalance()
                        + "\n\n");

        for (String stock :
                user.getPortfolio().keySet()) {

            outputArea.append(
                    stock
                            + " : "
                            + user.getPortfolio()
                            .get(stock)
                            + " shares\n");
        }
    }

    private void showTransactions() {

        outputArea.setText("");

        for (CodeAlpha_Transaction t :
                user.getTransactions()) {

            outputArea.append(
                    t.toString()
                            + "\n");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                CodeAlpha_StockTradingPlatform::new);
    }
}