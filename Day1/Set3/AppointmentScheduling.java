package Day1_Set3;

import java.util.Arrays;
import java.util.Comparator;

public class AppointmentScheduling {

    static class Appointment {

        String name;
        String start;
        String end;

        Appointment(String name, String start, String end) {

            this.name = name;
            this.start = start;
            this.end = end;
        }
    }


    public static int greedy(Appointment[] arr) {

        int count = 0;

        String lastEnd = "09:00:00";

        System.out.print("Selected Appointments: ");

        for (Appointment a : arr) {

            if (a.start.compareTo(lastEnd) >= 0) {

                System.out.print(a.name + " ");

                lastEnd = a.end;

                count++;
            }
        }

        System.out.println();

        return count;
    }

  

    public static int findPrevious(Appointment[] arr, int i) {

        int low = 0;
        int high = i - 1;
        int result = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid].end.compareTo(arr[i].start) <= 0) {

                result = mid;

                low = mid + 1;

            } else {

                high = mid - 1;
            }
        }

        return result;
    }


    public static int dynamicProgramming(Appointment[] arr) {

        int n = arr.length;

        int[] dp = new int[n + 1];

        int[] previous = new int[n];

        dp[0] = 0;

        for (int i = 1; i <= n; i++) {

            previous[i - 1] = findPrevious(arr, i - 1);

            int include = 1 + dp[previous[i - 1] + 1];

            int exclude = dp[i - 1];

            dp[i] = Math.max(include, exclude);
        }

        System.out.println("DP Array: " +
                           Arrays.toString(dp));


        String[] selected = new String[n];

        int count = 0;

        int i = n;

        while (i > 0) {

            int include = 1 + dp[previous[i - 1] + 1];

            if (include > dp[i - 1]) {

                selected[count++] = arr[i - 1].name;

                i = previous[i - 1] + 1;

            } else {

                i--;
            }
        }

        System.out.print("Selected Appointments: ");

        for (int j = count - 1; j >= 0; j--) {

            System.out.print(selected[j] + " ");
        }

        System.out.println();

        return dp[n];
    }

    public static void main(String[] args) {

        Appointment[] arr = {

            new Appointment("A", "09:00:00", "11:00:00"),
            new Appointment("B", "09:00:00", "09:30:00"),
            new Appointment("C", "09:30:00", "10:00:00"),
            new Appointment("D", "10:00:00", "10:30:00"),
            new Appointment("E", "10:30:00", "11:00:00"),
            new Appointment("F", "09:45:00", "10:45:00")
        };


        Arrays.sort(arr, Comparator.comparing(a -> a.end));

        System.out.println("Total Appointments: " +
                           arr.length);


        System.out.println("\n===== GREEDY ALGORITHM =====");

        int greedyResult = greedy(arr);

        System.out.println("Maximum Appointments: " +
                           greedyResult);


        System.out.println("\n===== DYNAMIC PROGRAMMING =====");

        int dpResult = dynamicProgramming(arr);

        System.out.println("Maximum Appointments: " +
                           dpResult);


        System.out.println("\n===== COMPARISON =====");

        System.out.println("Greedy Result: " + greedyResult);

        System.out.println("DP Result: " + dpResult);

        System.out.println("Results Match: " +
                           (greedyResult == dpResult));

        System.out.println("\nGreedy Time: O(n log n)");
        System.out.println("DP Time: O(n log n)");

        System.out.println("Greedy Space after sorting: O(1)");
        System.out.println("DP Space: O(n)");
    }
}
Output:
Total Appointments: 6

===== GREEDY ALGORITHM =====
Selected Appointments: B C D E 
Maximum Appointments: 4

===== DYNAMIC PROGRAMMING =====
DP Array: [0, 1, 2, 3, 3, 3, 4]
Selected Appointments: B C D E 
Maximum Appointments: 4

===== COMPARISON =====
Greedy Result: 4
DP Result: 4
Results Match: true

Greedy Time: O(n log n)
DP Time: O(n log n)
Greedy Space after sorting: O(1)
DP Space: O(n)

