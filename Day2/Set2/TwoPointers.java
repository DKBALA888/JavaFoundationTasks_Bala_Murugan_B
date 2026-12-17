package Day2_Set2;

import java.util.Arrays;

public class TwoPointers {

    public static int[] merge(int[] a, int[] b) {

        int[] result = new int[a.length + b.length];

        int i = 0;
        int j = 0;
        int k = 0;


        while (i < a.length && j < b.length) {

            if (a[i] <= b[j]) {

                result[k] = a[i];
                i++;

            } else {

                result[k] = b[j];
                j++;
            }

            k++;
        }


        while (i < a.length) {

            result[k] = a[i];

            i++;
            k++;
        }


        while (j < b.length) {

            result[k] = b[j];

            j++;
            k++;
        }

        return result;
    }

    public static void displayResult(int[] a, int[] b) {

        System.out.println("Regional Office 1: " +
                           Arrays.toString(a));

        System.out.println("Regional Office 2: " +
                           Arrays.toString(b));

        int[] result = merge(a, b);

        System.out.println("Merged Claims: " +
                           Arrays.toString(result));

        System.out.println("Total Claims: " +
                           result.length);
    }

    public static void main(String[] args) {


        int[] office1 = {
            1001, 1003, 1005, 1007, 1009,
            1011, 1013, 1015
        };

        int[] office2 = {
            1002, 1004, 1006, 1008,
            1010, 1012, 1014
        };

        System.out.println("===== NORMAL TEST =====");

        displayResult(office1, office2);


        System.out.println("\n===== DUPLICATE TEST =====");

        int[] duplicate1 = {1001, 1003, 1005};

        int[] duplicate2 = {1001, 1004, 1005};

        displayResult(duplicate1, duplicate2);


        System.out.println("\n===== ONE EMPTY ARRAY TEST =====");

        int[] empty = {};

        displayResult(empty, office2);


        System.out.println("\n===== BOTH EMPTY ARRAYS TEST =====");

        displayResult(empty, empty);


        System.out.println("\n===== DIFFERENT LENGTHS TEST =====");

        int[] a = {1001, 1002};

        int[] b = {1003, 1004, 1005, 1006};

        displayResult(a, b);


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Time Complexity: O(n + m)");

        System.out.println("Output Space: O(n + m)");

        System.out.println("Auxiliary Space excluding output: O(1)");

        System.out.println("Extra Sorting Required: No");
    }
}
Output:
===== NORMAL TEST =====
Regional Office 1: [1001, 1003, 1005, 1007, 1009, 1011, 1013, 1015]
Regional Office 2: [1002, 1004, 1006, 1008, 1010, 1012, 1014]
Merged Claims: [1001, 1002, 1003, 1004, 1005, 1006, 1007, 1008, 1009, 1010, 1011, 1012, 1013, 1014, 1015]
Total Claims: 15

===== DUPLICATE TEST =====
Regional Office 1: [1001, 1003, 1005]
Regional Office 2: [1001, 1004, 1005]
Merged Claims: [1001, 1001, 1003, 1004, 1005, 1005]
Total Claims: 6

===== ONE EMPTY ARRAY TEST =====
Regional Office 1: []
Regional Office 2: [1002, 1004, 1006, 1008, 1010, 1012, 1014]
Merged Claims: [1002, 1004, 1006, 1008, 1010, 1012, 1014]
Total Claims: 7

===== BOTH EMPTY ARRAYS TEST =====
Regional Office 1: []
Regional Office 2: []
Merged Claims: []
Total Claims: 0

===== DIFFERENT LENGTHS TEST =====
Regional Office 1: [1001, 1002]
Regional Office 2: [1003, 1004, 1005, 1006]
Merged Claims: [1001, 1002, 1003, 1004, 1005, 1006]
Total Claims: 6

===== COMPLEXITY =====
Time Complexity: O(n + m)
Output Space: O(n + m)
Auxiliary Space excluding output: O(1)
Extra Sorting Required: No
