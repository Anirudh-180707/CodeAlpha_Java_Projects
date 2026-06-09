public class CodeAlpha_Reservation {

    private String customerName;
    private int roomNumber;
    private String category;
    private double payment;

    public CodeAlpha_Reservation(String customerName,
                                 int roomNumber,
                                 String category,
                                 double payment) {

        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.payment = payment;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getCategory() {
        return category;
    }

    public double getPayment() {
        return payment;
    }

    @Override
    public String toString() {

        return customerName
                + " | Room "
                + roomNumber
                + " | "
                + category
                + " | ₹"
                + payment;
    }
}