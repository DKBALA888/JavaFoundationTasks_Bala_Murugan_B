package Day2_Set3;

import java.util.Locale;

public class TwoPointers {

    public static boolean isPalindrome(String route) {


        String normalized = route.toUpperCase(Locale.ROOT)
                                 .replaceAll("[^A-Z0-9]+", " ")
                                 .trim();


        if (normalized.isEmpty()) {

            System.out.println("Comparisons: 0");

            return true;
        }


        String[] hubs = normalized.split("\\s+");

        int left = 0;

        int right = hubs.length - 1;

        int comparisons = 0;

        while (left < right) {

            comparisons++;

            if (!hubs[left].equals(hubs[right])) {

                System.out.println("Comparisons: " +
                                   comparisons);

                return false;
            }

            left++;
            right--;
        }

        System.out.println("Comparisons: " +
                           comparisons);

        return true;
    }

    public static void testRoute(String route) {

        System.out.println("Route: " + route);

        boolean result = isPalindrome(route);

        System.out.println("Is Palindrome: " + result);
    }

    public static void main(String[] args) {


        System.out.println("===== PALINDROME TEST =====");

        testRoute("HUB101 -> HUB102 -> HUB103 -> HUB102 -> HUB101");


        System.out.println("\n===== NON-PALINDROME TEST =====");

        testRoute("HUB101 -> HUB102 -> HUB103");


        System.out.println("\n===== CASE INSENSITIVE TEST =====");

        testRoute("HUB101 -> hub102 -> Hub101");


        System.out.println("\n===== SEPARATOR TEST =====");

        testRoute("HUB101 / HUB102 - HUB101");


        System.out.println("\n===== DUPLICATE HUB TEST =====");

        testRoute("HUB101 -> HUB101 -> HUB101");


        System.out.println("\n===== SINGLE HUB TEST =====");

        testRoute("HUB101");


        System.out.println("\n===== EMPTY INPUT TEST =====");

        testRoute("");


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Two Pointers Time: O(n)");

        System.out.println("Two Pointers Auxiliary Space: O(1)");

        System.out.println("String Normalization Space: O(L)");
    }
}
Output:
===== PALINDROME TEST =====
Route: HUB101 -> HUB102 -> HUB103 -> HUB102 -> HUB101
Comparisons: 2
Is Palindrome: true

===== NON-PALINDROME TEST =====
Route: HUB101 -> HUB102 -> HUB103
Comparisons: 1
Is Palindrome: false

===== CASE INSENSITIVE TEST =====
Route: HUB101 -> hub102 -> Hub101
Comparisons: 1
Is Palindrome: true

===== SEPARATOR TEST =====
Route: HUB101 / HUB102 - HUB101
Comparisons: 1
Is Palindrome: true

===== DUPLICATE HUB TEST =====
Route: HUB101 -> HUB101 -> HUB101
Comparisons: 1
Is Palindrome: true

===== SINGLE HUB TEST =====
Route: HUB101
Comparisons: 0
Is Palindrome: true

===== EMPTY INPUT TEST =====
Route: 
Comparisons: 0
Is Palindrome: true

===== COMPLEXITY =====
Two Pointers Time: O(n)
Two Pointers Auxiliary Space: O(1)
String Normalization Space: O(L)

Output
