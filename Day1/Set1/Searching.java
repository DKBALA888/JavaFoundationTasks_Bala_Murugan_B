package Day1_Set1;

import java.util.Scanner;

public class Searching {

    static Order[] orders = RetailOrderDesk.orders;

    public static void linearSearch(int target) {

        int count = 0;

        for (int i = 0; i < orders.length; i++) {

            count++;

            if (orders[i].orderId == target) {

                System.out.println("Order Found:");
                orders[i].display();

                System.out.println("Comparisons: " + count);
                return;
            }
        }

        System.out.println("Order Not Found");
        System.out.println("Comparisons: " + count);
    }

    public static void binarySearch(int target) {

        int low = 0;
        int high = orders.length - 1;
        int count = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            count++;

            if (orders[mid].orderId == target) {

                System.out.println("Order Found:");
                orders[mid].display();

                System.out.println("Comparisons: " + count);
                return;

            } else if (target < orders[mid].orderId) {

                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        System.out.println("Order Not Found");
        System.out.println("Comparisons: " + count);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int target = 1019;
        System.out.println("\nLinear Search:");
        linearSearch(target);

        System.out.println("\nBinary Search:");
        binarySearch(target);

        sc.close();
    }
} 
Output:

Linear Search:
Order Found:
1019 C119 4000.0 2026-12-17 09:19:05
Comparisons: 19

Binary Search:
Order Found:
1019 C119 4000.0 2026-12-17 09:19:05
Comparisons: 4
