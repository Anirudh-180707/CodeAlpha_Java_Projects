import java.util.*;

public class CodeAlpha_User {

    private String name;
    private double balance;

    private HashMap<String, Integer> portfolio;
    private ArrayList<CodeAlpha_Transaction> transactions;

    public CodeAlpha_User(String name, double balance) {

        this.name = name;
        this.balance = balance;

        portfolio = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public double getBalance() {
        return balance;
    }

    public HashMap<String, Integer> getPortfolio() {
        return portfolio;
    }

    public ArrayList<CodeAlpha_Transaction> getTransactions() {
        return transactions;
    }

    public String getName() {
        return name;
    }

    public void buyStock(CodeAlpha_Stock stock, int qty) {

        double cost = stock.getPrice() * qty;

        if (cost > balance) {
            return;
        }

        balance -= cost;

        portfolio.put(
                stock.getSymbol(),
                portfolio.getOrDefault(
                        stock.getSymbol(), 0) + qty);

        transactions.add(
                new CodeAlpha_Transaction(
                        "BUY",
                        stock.getSymbol(),
                        qty,
                        cost));
    }

    public boolean sellStock(CodeAlpha_Stock stock, int qty) {

        int owned =
                portfolio.getOrDefault(
                        stock.getSymbol(), 0);

        if (owned < qty) {
            return false;
        }

        double revenue =
                stock.getPrice() * qty;

        balance += revenue;

        portfolio.put(
                stock.getSymbol(),
                owned - qty);

        transactions.add(
                new CodeAlpha_Transaction(
                        "SELL",
                        stock.getSymbol(),
                        qty,
                        revenue));

        return true;
    }
}