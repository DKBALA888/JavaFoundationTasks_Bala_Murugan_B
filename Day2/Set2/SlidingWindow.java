package Day2_Set2;

public class SlidingWindow {

    public static void findLongestRun(int[] claims) {

        if (claims.length == 0) {

            System.out.println("No Claims Data Available");
            System.out.println("Longest Run: 0 days");

            return;
        }

        int left = 0;
        int maxLength = 0;
        int startIndex = -1;

        for (int right = 0; right < claims.length; right++) {


            if (claims[right] <= 100) {

                left = right + 1;

            } else {

                int length = right - left + 1;

                if (length > maxLength) {

                    maxLength = length;
                    startIndex = left;
                }
            }
        }

        System.out.println("Total Days: " + claims.length);

        System.out.println("Longest Run: " +
                           maxLength + " days");

        if (maxLength > 0) {

            System.out.println("Starting Day: " +
                               (startIndex + 1));

            System.out.println("Ending Day: " +
                               (startIndex + maxLength));

            System.out.print("Claims During This Period: ");

            for (int i = startIndex;
                 i < startIndex + maxLength; i++) {

                System.out.print(claims[i] + " ");
            }

            System.out.println();

        } else {

            System.out.println("No Claim Spike Found");
        }
    }

    public static void main(String[] args) {

        int[] claims = {

            80, 90, 110, 120, 130,
            95, 105, 115, 90, 85,

            120, 135, 150, 160, 175,
            180, 140, 95, 100, 110,

            125, 130, 90, 85, 105,
            115, 120, 95, 80, 70
        };


        System.out.println("===== NORMAL TEST =====");

        findLongestRun(claims);


        System.out.println("\n===== EMPTY INPUT TEST =====");

        int[] empty = {};

        findLongestRun(empty);


        System.out.println("\n===== DUPLICATE VALUES TEST =====");

        int[] duplicates = {120, 120, 120, 90, 110};

        findLongestRun(duplicates);


        System.out.println("\n===== NO SPIKE TEST =====");

        int[] noSpike = {80, 90, 100, 95};

        findLongestRun(noSpike);


        System.out.println("\n===== ALL DAYS SPIKE TEST =====");

        int[] allSpike = {110, 120, 130, 140};

        findLongestRun(allSpike);


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Sliding Window Time: O(n)");

        System.out.println("Sliding Window Space: O(1)");

        System.out.println("Brute Force Time: O(n^2)");
    }
}
Output:
===== NORMAL TEST =====
Total Days: 30
Longest Run: 7 days
Starting Day: 11
Ending Day: 17
Claims During This Period: 120 135 150 160 175 180 140 

===== EMPTY INPUT TEST =====
No Claims Data Available
Longest Run: 0 days

===== DUPLICATE VALUES TEST =====
Total Days: 5
Longest Run: 3 days
Starting Day: 1
Ending Day: 3
Claims During This Period: 120 120 120 

===== NO SPIKE TEST =====
Total Days: 4
Longest Run: 0 days
No Claim Spike Found

===== ALL DAYS SPIKE TEST =====
Total Days: 4
Longest Run: 4 days
Starting Day: 1
Ending Day: 4
Claims During This Period: 110 120 130 140 

===== COMPLEXITY =====
Sliding Window Time: O(n)
Sliding Window Space: O(1)
Brute Force Time: O(n^2)
