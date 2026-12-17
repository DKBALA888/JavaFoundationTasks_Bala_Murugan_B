package Day1_Set3;

public class AppointmentSorting {

    static int selectionSwaps = 0;
    static int quickSwaps = 0;


    public static int compare(Patient a, Patient b) {

        if (a.urgency != b.urgency) {

            return Integer.compare(a.urgency, b.urgency);
        }

        return a.arrivalTime.compareTo(b.arrivalTime);
    }


    public static void selectionSort(Patient[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            int min = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (compare(arr[j], arr[min]) < 0) {

                    min = j;
                }
            }

            if (min != i) {

                Patient temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;

                selectionSwaps++;
            }
        }
    }


    public static void quickSort(Patient[] arr,
                                 int low, int high) {

        if (low < high) {

            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }


    public static int partition(Patient[] arr,
                                int low, int high) {

        Patient pivot = arr[high];

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (compare(arr[j], pivot) <= 0) {

                i++;

                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }


    public static void swap(Patient[] arr, int i, int j) {

        if (i != j) {

            Patient temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            quickSwaps++;
        }
    }

    public static void main(String[] args) {

        Patient[] selection = HospitalData.patients.clone();

        Patient[] quick = HospitalData.patients.clone();


        long start = System.nanoTime();

        selectionSort(selection);

        long selectionTime = System.nanoTime() - start;


        start = System.nanoTime();

        quickSort(quick, 0, quick.length - 1);

        long quickTime = System.nanoTime() - start;


        System.out.println("Total Appointments: " +
                           selection.length);

        System.out.println("\n===== SELECTION SORT =====");

        for (Patient p : selection) {

            p.display();
        }

        System.out.println("Number of Swaps: " +
                           selectionSwaps);

        System.out.println("Execution Time: " +
                           selectionTime + " ns");


        System.out.println("\n===== QUICK SORT =====");

        for (Patient p : quick) {

            p.display();
        }

        System.out.println("Number of Swaps: " +
                           quickSwaps);

        System.out.println("Execution Time: " +
                           quickTime + " ns");


        boolean match = true;

        for (int i = 0; i < selection.length; i++) {

            if (compare(selection[i], quick[i]) != 0) {

                match = false;
                break;
            }
        }


        System.out.println("\n===== COMPARISON =====");

        System.out.println("Selection Sort Swaps: " +
                           selectionSwaps);

        System.out.println("Quick Sort Swaps: " +
                           quickSwaps);

        System.out.println("Selection Sort Time: " +
                           selectionTime + " ns");

        System.out.println("Quick Sort Time: " +
                           quickTime + " ns");

        System.out.println("Selection Sort Time: " +
                           selectionTime / 1000000.0 + " ms");

        System.out.println("Quick Sort Time: " +
                           quickTime / 1000000.0 + " ms");

        System.out.println("Sorted Results Match: " + match);

        System.out.println("Selection Sort Complexity: O(n^2)");

        System.out.println("Quick Sort Average Complexity: O(n log n)");
    }
}
Output:
Total Appointments: 30

===== SELECTION SORT =====
1004 Ravi 1 09:00:30 10:45:00
1002 Bala 1 09:10:25 10:15:00
1007 Karthik 1 09:12:20 11:30:00
1012 Vijay 1 09:40:15 12:30:00
1015 Manoj 1 09:55:45 13:15:00
1019 Hari 1 10:15:25 14:00:00
1022 Deepa 1 10:30:40 14:45:00
1025 Ganesh 1 10:45:55 15:30:00
1029 Santhosh 1 11:05:35 16:15:00
1001 Arun 2 09:05:10 10:00:00
1005 Priya 2 09:15:45 11:00:00
1010 Anitha 2 09:18:50 12:15:00
1008 Meena 2 09:25:35 11:45:00
1001 Arun 2 09:35:40 10:00:00
1014 Geetha 2 09:50:30 13:00:00
1017 Ajay 2 10:05:10 13:30:00
1020 Kavya 2 10:20:50 14:15:00
1023 Mohan 2 10:35:20 15:00:00
1027 Swathi 2 10:55:15 15:45:00
1030 Lakshmi 2 11:10:50 16:30:00
1003 Kumar 3 09:02:15 10:30:00
1006 Divya 3 09:20:05 11:15:00
1009 Suresh 3 09:30:10 12:00:00
1013 Ram 3 09:45:25 12:45:00
1006 Divya 3 10:00:20 11:15:00
1018 Nisha 3 10:10:35 13:45:00
1021 Surya 3 10:25:15 14:30:00
1024 Rani 3 10:40:30 15:15:00
1021 Surya 3 10:50:45 14:30:00
1028 Vimal 3 11:00:25 16:00:00
Number of Swaps: 24
Execution Time: 146700 ns

===== QUICK SORT =====
1004 Ravi 1 09:00:30 10:45:00
1002 Bala 1 09:10:25 10:15:00
1007 Karthik 1 09:12:20 11:30:00
1012 Vijay 1 09:40:15 12:30:00
1015 Manoj 1 09:55:45 13:15:00
1019 Hari 1 10:15:25 14:00:00
1022 Deepa 1 10:30:40 14:45:00
1025 Ganesh 1 10:45:55 15:30:00
1029 Santhosh 1 11:05:35 16:15:00
1001 Arun 2 09:05:10 10:00:00
1005 Priya 2 09:15:45 11:00:00
1010 Anitha 2 09:18:50 12:15:00
1008 Meena 2 09:25:35 11:45:00
1001 Arun 2 09:35:40 10:00:00
1014 Geetha 2 09:50:30 13:00:00
1017 Ajay 2 10:05:10 13:30:00
1020 Kavya 2 10:20:50 14:15:00
1023 Mohan 2 10:35:20 15:00:00
1027 Swathi 2 10:55:15 15:45:00
1030 Lakshmi 2 11:10:50 16:30:00
1003 Kumar 3 09:02:15 10:30:00
1006 Divya 3 09:20:05 11:15:00
1009 Suresh 3 09:30:10 12:00:00
1013 Ram 3 09:45:25 12:45:00
1006 Divya 3 10:00:20 11:15:00
1018 Nisha 3 10:10:35 13:45:00
1021 Surya 3 10:25:15 14:30:00
1024 Rani 3 10:40:30 15:15:00
1021 Surya 3 10:50:45 14:30:00
1028 Vimal 3 11:00:25 16:00:00
Number of Swaps: 46
Execution Time: 55100 ns

===== COMPARISON =====
Selection Sort Swaps: 24
Quick Sort Swaps: 46
Selection Sort Time: 146700 ns
Quick Sort Time: 55100 ns
Selection Sort Time: 0.1467 ms
Quick Sort Time: 0.0551 ms
Sorted Results Match: true
Selection Sort Complexity: O(n^2)
Quick Sort Average Complexity: O(n log n)
