package Day2_Set1;

import java.util.Scanner;

public class TwoPointers {

    public static void findPairs(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        int count = 0;
        int comparisons = 0;

        while (left < right) {

            int sum = arr[left] + arr[right];

            comparisons++;

            if (sum == target) {

                System.out.println(arr[left] + " + " +
                                   arr[right] + " = " + target);

                count++;

                left++;
                right--;

            } else if (sum < target) {

                left++;

            } else {

                right--;
            }
        }

        System.out.println("Total Pairs: " + count);
        System.out.println("Comparisons: " + comparisons);

        if (count == 0) {
            System.out.println("No pairs found");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] orders = {
            100, 200, 300, 400, 500,
            600, 700, 800, 900, 1000,
            1100, 1200, 1300, 1400, 1500
        };

        System.out.println("Order Values:");

        for (int value : orders) {
            System.out.print(value + " ");
        }

        System.out.print("\nEnter Gift Card Value: ");

        int target = 1247;

        System.out.println("\n===== MATCHING PAIRS =====");

        findPairs(orders, target);

        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Two Pointers Time: O(n)");
        System.out.println("Two Pointers Space: O(1)");

        System.out.println("Brute Force Time: O(n^2)");
        System.out.println("Brute Force Space: O(1)");

        sc.close();
    }
}
Output:
Order Values:
100 200 300 400 500 600 700 800 900 1000 1100 1200 1300 1400 1500 
Enter Gift Card Value: 
===== MATCHING PAIRS =====
Total Pairs: 0
Comparisons: 14
No pairs found

===== COMPLEXITY =====
Two Pointers Time: O(n)
Two Pointers Space: O(1)
Brute Force Time: O(n^2)
Brute Force Space: O(1)
