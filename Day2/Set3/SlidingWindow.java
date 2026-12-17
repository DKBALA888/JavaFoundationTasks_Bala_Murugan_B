package Day2_Set3;

public class SlidingWindow {

    public static void findMaxAverage(int[] parcels, int k) {

        if (k <= 0 || parcels.length < k) {

            System.out.println("Insufficient Data");
            return;
        }

        int windowSum = 0;


        for (int i = 0; i < k; i++) {

            windowSum += parcels[i];
        }

        int maxSum = windowSum;

        int startIndex = 0;

        int windows = 1;


        for (int i = k; i < parcels.length; i++) {

            windowSum = windowSum + parcels[i]
                                  - parcels[i - k];

            windows++;

            if (windowSum > maxSum) {

                maxSum = windowSum;

                startIndex = i - k + 1;
            }
        }

        double maxAverage = (double) maxSum / k;

        System.out.println("Total Hours: " +
                           parcels.length);

        System.out.println("Window Size: " +
                           k + " hours");

        System.out.println("\n===== BUSIEST WINDOW =====");

        System.out.printf("Start Time: %02d:00%n",
                          startIndex);

        System.out.printf("End Time: %02d:00%n",
                          startIndex + k);

        System.out.print("Hourly Parcel Counts: ");

        for (int i = startIndex;
             i < startIndex + k; i++) {

            System.out.print(parcels[i] + " ");
        }

        System.out.println();

        System.out.println("Total Parcels: " + maxSum);

        System.out.println("Highest Average: " +
                           maxAverage);

        System.out.println("Windows Checked: " +
                           windows);

        // Benchmark Comparison

        int bruteForceOperations = windows * k;

        int slidingWindowOperations =
                k + 2 * (parcels.length - k);

        System.out.println("\n===== BENCHMARK =====");

        System.out.println("Brute Force Operations: " +
                           bruteForceOperations);

        System.out.println("Sliding Window Operations: " +
                           slidingWindowOperations);
    }

    public static void main(String[] args) {

        int[] parcels = {

            50, 40, 30, 25, 35, 60,
            100, 150, 200, 250, 300, 280,
            260, 240, 220, 300, 350, 400,
            450, 500, 420, 300, 200, 100
        };

        findMaxAverage(parcels, 4);


        System.out.println("\n===== EMPTY INPUT TEST =====");

        findMaxAverage(new int[]{}, 4);


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Brute Force Time: O(n * k)");

        System.out.println("Sliding Window Time: O(n)");

        System.out.println("Auxiliary Space: O(1)");
    }
}
Output:
Total Hours: 24
Window Size: 4 hours

===== BUSIEST WINDOW =====
Start Time: 17:00
End Time: 21:00
Hourly Parcel Counts: 400 450 500 420 
Total Parcels: 1770
Highest Average: 442.5
Windows Checked: 21

===== BENCHMARK =====
Brute Force Operations: 84
Sliding Window Operations: 44

===== EMPTY INPUT TEST =====
Insufficient Data

===== COMPLEXITY =====
Brute Force Time: O(n * k)
Sliding Window Time: O(n)
Auxiliary Space: O(1)
