package Day1_Set2;

import java.time.LocalDateTime;

public class Transaction {

    int transactionId;
    String account;
    double amount;
    String merchant;
    LocalDateTime timestamp;

    public Transaction(int transactionId, String account,
                       double amount, String merchant,
                       String timestamp) {

        this.transactionId = transactionId;
        this.account = account;
        this.amount = amount;
        this.merchant = merchant;

        this.timestamp = LocalDateTime.parse(
                timestamp.replace(" ", "T"));
    }

    public void display() {

        System.out.println(transactionId + " " +
                           account + " " +
                           amount + " " +
                           merchant + " " +
                           timestamp);
    }
}
