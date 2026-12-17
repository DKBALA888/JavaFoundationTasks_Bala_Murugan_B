package Day1_Set1;

public class Order {

    int orderId;
    String customerId;
    double amount;
    String createdAt;

    public Order(int orderId, String customerId,
                 double amount, String createdAt) {

        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
        this.createdAt = createdAt;
    }

    public void display() {
        System.out.println(orderId + " " +
                           customerId + " " +
                           amount + " " +
                           createdAt);
    }
}
