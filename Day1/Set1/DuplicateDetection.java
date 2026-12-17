package Day1_Set1;

import java.util.HashSet;

public class DuplicateDetection {

    static Order[] orders = RetailOrderDesk.orders;

    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        int count = 0;

        for (int i = 0; i < orders.length; i++) {

            Order order = orders[i];

            String minute = order.createdAt.substring(0, 16);

            String key = order.customerId + "|" 
                       + order.amount + "|" + minute;

            if (set.contains(key)) {

                System.out.println("Duplicate Order Found:");
                order.display();
                count++;

            } else {

                set.add(key);
            }
        }

        System.out.println("Total Orders: " + orders.length);
        System.out.println("Duplicate Orders: " + count);
        System.out.println("Unique Orders: " 
                           + (orders.length - count));
    }
}
Output:

Duplicate Order Found:
1011 C101 500.0 2026-12-17 09:10:40
Duplicate Order Found:
1016 C106 2200.0 2026-12-17 09:12:45
Total Orders: 20
Duplicate Orders: 2
Unique Orders: 18
