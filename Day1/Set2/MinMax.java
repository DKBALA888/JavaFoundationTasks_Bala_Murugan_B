package Day1_Set2;

public class MinMax {

    static int bruteCount = 0;

    static int divideCount = 0;

    static class Result {

        double min;
        double max;

        Result(double min, double max) {

            this.min = min;
            this.max = max;
        }
    }


    public static Result bruteForce(Transaction[] arr) {

        double min = arr[0].amount;

        double max = arr[0].amount;

        for (int i = 1; i < arr.length; i++) {

            bruteCount++;

            if (arr[i].amount < min) {

                min = arr[i].amount;
            }

            bruteCount++;

            if (arr[i].amount > max) {

                max = arr[i].amount;
            }
        }

        return new Result(min, max);
    }

    // Divide-and-Conquer

    public static Result divideConquer(Transaction[] arr,
                                       int low, int high) {

        // Single element

        if (low == high) {

            return new Result(arr[low].amount,
                              arr[low].amount);
        }

        // Two elements

        if (high == low + 1) {

            divideCount++;

            if (arr[low].amount < arr[high].amount) {

                return new Result(arr[low].amount,
                                  arr[high].amount);

            } else {

                return new Result(arr[high].amount,
                                  arr[low].amount);
            }
        }

        int mid = (low + high) / 2;

        Result left = divideConquer(arr, low, mid);

        Result right = divideConquer(arr, mid + 1, high);

        divideCount += 2;

        double min = Math.min(left.min, right.min);

        double max = Math.max(left.max, right.max);

        return new Result(min, max);
    }

    public static void main(String[] args) {

        Transaction[] arr = BankData.transactions;

        Result brute = bruteForce(arr);

        Result divide = divideConquer(arr, 0, arr.length - 1);

        System.out.println("Total Transactions: " + arr.length);

        System.out.println("\n===== BRUTE FORCE =====");

        System.out.println("Minimum Amount: " + brute.min);
        System.out.println("Maximum Amount: " + brute.max);
        System.out.println("Comparisons: " + bruteCount);

        System.out.println("\n===== DIVIDE AND CONQUER =====");

        System.out.println("Minimum Amount: " + divide.min);
        System.out.println("Maximum Amount: " + divide.max);
        System.out.println("Comparisons: " + divideCount);

        System.out.println("\n===== COMPARISON =====");

        System.out.println("Comparisons Saved: " +
                           (bruteCount - divideCount));

        System.out.println("Results Match: " +
                (brute.min == divide.min &&
                 brute.max == divide.max));
    }
}
Output:
Total Transactions: 30

===== BRUTE FORCE =====
Minimum Amount: 100.0
Maximum Amount: 4500.0
Comparisons: 58

===== DIVIDE AND CONQUER =====
Minimum Amount: 100.0
Maximum Amount: 4500.0
Comparisons: 44

===== COMPARISON =====
Comparisons Saved: 14
Results Match: true


  Comparison
Brute Force=58 comparisons

Divide-and-Conquer=44 comparisons

Divide-and-Conquer reduces the number of comparisons by approximately 24% for this dataset.
Algorithm	          Best	Average	Worst	Space
Brute Force	         O(n)	 O(n)	  O(n)	O(1)
Divide-and-Conquer	 O(n)	 O(n)	 O(n)	  O(log n)
Both algorithms have the same time complexity, but Divide-and-Conquer performs fewer amount comparisons in this implementation.
