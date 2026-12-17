package Day1_Set2;

import java.util.Arrays;

public class StatementSorting {

    public static void insertionSort(Transaction[] arr) {

        for (int i = 1; i < arr.length; i++) {

            Transaction key = arr[i];

            int j = i - 1;

            while (j >= 0 &&
                   arr[j].timestamp.isAfter(key.timestamp)) {

                arr[j + 1] = arr[j];

                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void mergeSort(Transaction[] arr,
                                 int left, int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    public static void merge(Transaction[] arr,
                             int left, int mid, int right) {

        Transaction[] temp =
                new Transaction[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {

            if (arr[i].timestamp.compareTo(arr[j].timestamp) <= 0) {

                temp[k++] = arr[i++];

            } else {

                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int p = 0; p < temp.length; p++) {
            arr[left + p] = temp[p];
        }
    }

    public static void display(Transaction[] arr) {

        for (Transaction t : arr) {
            t.display();
        }
    }

    public static void main(String[] args) {

        Transaction[] all = BankData.transactions;

        Transaction[] customer = new Transaction[all.length];

        int count = 0;

        for (Transaction t : all) {

            if (t.account.equals("A101")) {

                customer[count++] = t;
            }
        }

        customer = Arrays.copyOf(customer, count);

        Transaction[] insertion = customer.clone();

        Transaction[] merge = customer.clone();

        System.out.println("===== ORIGINAL STATEMENT =====");

        display(customer);

        insertionSort(insertion);

        System.out.println("\n===== INSERTION SORT =====");

        display(insertion);

        mergeSort(merge, 0, merge.length - 1);

        System.out.println("\n===== MERGE SORT =====");

        display(merge);

        System.out.println("\nResults Match: " +
                           Arrays.equals(insertion, merge));
    }
}  
Output:

===== ORIGINAL STATEMENT =====
1001 A101 500.0 SHOP 2026-12-17T09:10:50
1002 A101 1200.0 MART 2026-12-17T09:05
1003 A101 750.0 BOOKS 2026-12-17T09:08
1004 A101 1500.0 CAFE 2026-12-17T09:05
1011 A101 500.0 SHOP 2026-12-17T09:11:20

===== INSERTION SORT =====
1002 A101 1200.0 MART 2026-12-17T09:05
1004 A101 1500.0 CAFE 2026-12-17T09:05
1003 A101 750.0 BOOKS 2026-12-17T09:08
1001 A101 500.0 SHOP 2026-12-17T09:10:50
1011 A101 500.0 SHOP 2026-12-17T09:11:20

===== MERGE SORT =====
1002 A101 1200.0 MART 2026-12-17T09:05
1004 A101 1500.0 CAFE 2026-12-17T09:05
1003 A101 750.0 BOOKS 2026-12-17T09:08
1001 A101 500.0 SHOP 2026-12-17T09:10:50
1011 A101 500.0 SHOP 2026-12-17T09:11:20

Results Match: true
