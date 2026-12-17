package Day1_Set3;

import java.util.Random;

public class Searching {


    public static Patient[] generatePatients(int n) {

        Patient[] sample = HospitalData.patients;

        Patient[] arr = new Patient[n];

        for (int i = 0; i < n; i++) {

            Patient p = sample[i % sample.length];

            arr[i] = new Patient(
                1001 + i,
                p.name,
                p.urgency,
                p.arrivalTime,
                p.slot
            );
        }

        return arr;
    }


    public static int linearSearch(Patient[] arr, int target) {

        for (int i = 0; i < arr.length; i++) {

            if (arr[i].patientId == target) {
                return i;
            }
        }

        return -1;
    }


    public static int binarySearch(Patient[] arr, int target) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid].patientId == target) {

                return mid;

            } else if (target < arr[mid].patientId) {

                high = mid - 1;

            } else {

                low = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        Patient[] patients = generatePatients(20000);

        int[] targets = new int[1000];

        Random random = new Random(42);


        for (int i = 0; i < targets.length; i++) {

            targets[i] = 1001 + random.nextInt(patients.length);
        }


        for (int target : targets) {

            linearSearch(patients, target);
            binarySearch(patients, target);
        }


        int linearFound = 0;

        long start = System.nanoTime();

        for (int i = 0; i < targets.length; i++) {

            if (linearSearch(patients, targets[i]) != -1) {

                linearFound++;
            }
        }

        long linearTime = System.nanoTime() - start;


        int binaryFound = 0;

        start = System.nanoTime();

        for (int i = 0; i < targets.length; i++) {

            if (binarySearch(patients, targets[i]) != -1) {

                binaryFound++;
            }
        }

        long binaryTime = System.nanoTime() - start;


        System.out.println("Total Patients: " + patients.length);
        System.out.println("Total Lookups: " + targets.length);

        System.out.println("\n===== LINEAR SEARCH =====");

        System.out.println("Patients Found: " + linearFound);

        System.out.println("Execution Time: " +
                           linearTime + " ns");

        System.out.println("Execution Time: " +
                           linearTime / 1000000.0 + " ms");

        System.out.println("Average Time per Lookup: " +
                           (double) linearTime / targets.length + " ns");

        System.out.println("\n===== BINARY SEARCH =====");

        System.out.println("Patients Found: " + binaryFound);

        System.out.println("Execution Time: " +
                           binaryTime + " ns");

        System.out.println("Execution Time: " +
                           binaryTime / 1000000.0 + " ms");

        System.out.println("Average Time per Lookup: " +
                           (double) binaryTime / targets.length + " ns");


        System.out.println("\n===== COMPARISON =====");

        System.out.println("Found Counts Match: " +
                           (linearFound == binaryFound));

        if (binaryTime > 0) {

            System.out.println("Speed Ratio: " +
                               (double) linearTime / binaryTime);
        }

        System.out.println("Linear Search Complexity: O(n)");

        System.out.println("Binary Search Complexity: O(log n)");

        System.out.println("Space Complexity: O(1) for both");
    }
}
Output:
Total Patients: 20000
Total Lookups: 1000

===== LINEAR SEARCH =====
Patients Found: 1000
Execution Time: 3427000 ns
Execution Time: 3.427 ms
Average Time per Lookup: 3427.0 ns

===== BINARY SEARCH =====
Patients Found: 1000
Execution Time: 220800 ns
Execution Time: 0.2208 ms
Average Time per Lookup: 220.8 ns

===== COMPARISON =====
Found Counts Match: true
Speed Ratio: 15.520833333333334
Linear Search Complexity: O(n)
Binary Search Complexity: O(log n)
Space Complexity: O(1) for both
