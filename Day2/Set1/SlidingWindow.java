package Day2_Set1;

public class SlidingWindow {

    public static void main(String[] args) {


        int[] hourlyRates = {

            20, 15, 10, 10, 15, 25,
            40, 60, 80, 100, 120, 110,
            90, 85, 95, 120, 150, 180,
            220, 250, 210, 140, 80, 40
        };


        int[] requests = new int[1440];

        for (int i = 0; i < requests.length; i++) {

            requests[i] = hourlyRates[i / 60];
        }

        int k = 180;

        int windowSum = 0;


        for (int i = 0; i < k; i++) {

            windowSum += requests[i];
        }

        int maxSum = windowSum;

        int startIndex = 0;


        for (int i = k; i < requests.length; i++) {

            windowSum = windowSum + requests[i]
                                  - requests[i - k];

            if (windowSum > maxSum) {

                maxSum = windowSum;

                startIndex = i - k + 1;
            }
        }

        int endIndex = startIndex + k;

        System.out.println("Total Hours: 24");

        System.out.println("Total Records: " +
                           requests.length);

        System.out.println("Window Size: " + k +
                           " minutes");

        System.out.println("\n===== BUSIEST WINDOW =====");

        System.out.printf("Start Time: %02d:%02d%n",
                          startIndex / 60,
                          startIndex % 60);

        System.out.printf("End Time: %02d:%02d%n",
                          endIndex / 60,
                          endIndex % 60);

        System.out.println("Maximum Requests: " + maxSum);

        System.out.println("Average Requests Per Minute: " +
                           (double) maxSum / k);

        System.out.println("\nTime Complexity: O(n)");

        System.out.println("Auxiliary Space Complexity: O(1)");
    }
}
Output:
Total Hours: 24
Total Records: 1440
Window Size: 180 minutes

===== BUSIEST WINDOW =====
Start Time: 18:00
End Time: 21:00
Maximum Requests: 40800
Average Requests Per Minute: 226.66666666666666

Time Complexity: O(n)
Auxiliary Space Complexity: O(1)
