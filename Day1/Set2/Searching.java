package Day1_Set2;

public class Searching {

    public static int linearSearch(int[] arr, int target) {

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            count++;

            if (arr[i] == target) {
                break;
            }
        }

        return count;
    }

    public static int binarySearch(int[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;
        int count = 0;

        while (low <= high) {

            int mid = (low + high) / 2;

            count++;

            if (arr[mid] == target) {
                break;
            } else if (target < arr[mid]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 100000;

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = 1001 + i;
        }


        int linearBest = linearSearch(arr, arr[0]);

        int linearWorst = linearSearch(arr, arr[n - 1]);

        double linearAverage = (n + 1) / 2.0;


        int binaryBest = binarySearch(arr, arr[(n - 1) / 2]);

        int binaryWorst = 0;

        long total = 0;

        for (int i = 0; i < n; i++) {

            int count = binarySearch(arr, arr[i]);

            total += count;

            if (count > binaryWorst) {
                binaryWorst = count;
            }
        }

        double binaryAverage = (double) total / n;

        System.out.println("Total Transactions: " + n);

        System.out.println("\n===== LINEAR SEARCH =====");

        System.out.println("Best Case: " + linearBest);
        System.out.println("Average Case: " + linearAverage);
        System.out.println("Worst Case: " + linearWorst);

        System.out.println("\n===== BINARY SEARCH =====");

        System.out.println("Best Case: " + binaryBest);
        System.out.println("Average Case: " + binaryAverage);
        System.out.println("Worst Case: " + binaryWorst);
    }
}
Output:

Total Transactions: 100000

===== LINEAR SEARCH =====
Best Case: 1
Average Case: 50000.5
Worst Case: 100000

===== BINARY SEARCH =====
Best Case: 1
Average Case: 15.68946
Worst Case: 17
