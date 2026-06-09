public class CodeAlpha_Transaction {

    private String type;
    private String stockSymbol;
    private int quantity;
    private double amount;

    public CodeAlpha_Transaction(String type,
                                 String stockSymbol,
                                 int quantity,
                                 double amount) {

        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.amount = amount;
    }

    @Override
    public String toString() {

        return type +
                " | " +
                stockSymbol +
                " | Qty: " +
                quantity +
                " | Amount: ₹" +
                String.format("%.2f", amount);
    }
}