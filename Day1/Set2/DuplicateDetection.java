package Day1_Set2;

import java.util.HashMap;
import java.util.Arrays;
import java.util.Comparator;
import java.time.Duration;

public class DuplicateDetection {

    public static void main(String[] args) {

        Transaction[] arr = BankData.transactions.clone();

        Arrays.sort(arr,
                Comparator.comparing(t -> t.timestamp));

        HashMap<String, Transaction> map = new HashMap<>();

        int count = 0;

        for (Transaction t : arr) {

            String key = t.account + "|" +
                         t.amount + "|" +
                         t.merchant;

            if (map.containsKey(key)) {

                Transaction previous = map.get(key);

                long seconds = Duration.between(
                        previous.timestamp,
                        t.timestamp).getSeconds();

                if (seconds <= 60) {

                    System.out.println("Duplicate Posting Found:");

                    System.out.println("Previous Transaction: " +
                                       previous.transactionId);

                    System.out.println("Duplicate Transaction: " +
                                       t.transactionId);

                    System.out.println("Time Difference: " +
                                       seconds + " seconds");

                    System.out.println();

                    count++;
                }
            }

            map.put(key, t);
        }

        System.out.println("Total Transactions: " + arr.length);

        System.out.println("Duplicate Transactions: " + count);

        System.out.println("Unflagged Transactions: " +
                           (arr.length - count));
    }
}
Output:
Duplicate Posting Found:
Previous Transaction: 1001
Duplicate Transaction: 1011
Time Difference: 30 seconds

Duplicate Posting Found:
Previous Transaction: 1006
Duplicate Transaction: 1016
Time Difference: 60 seconds

Duplicate Posting Found:
Previous Transaction: 1021
Duplicate Transaction: 1026
Time Difference: 45 seconds

Total Transactions: 30
Duplicate Transactions: 3
Unflagged Transactions: 27



HashMap allows us to store both a key and a value.
Key   : A101|500.0|SHOP
Value : Previous transaction details


Whenever the same key appears again, we retrieve the previous transaction and compare the timestamps.
Operation	Complexity
HashMap insertion	O(1) average
HashMap searching	O(1) average
Duplicate detection scan	O(n) average
Including chronological sorting	O(n log n) average
Space complexity	O(n)
