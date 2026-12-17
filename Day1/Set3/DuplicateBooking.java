package Day1_Set3;

import java.util.HashSet;

public class DuplicateBooking {

    public static void main(String[] args) {

        Patient[] patients = HospitalData.patients;

        HashSet<String> set = new HashSet<>();

        int count = 0;

        for (int i = 0; i < patients.length; i++) {

            Patient p = patients[i];

            String key = p.patientId + "|" + p.slot;

            if (set.contains(key)) {

                System.out.println("Double Booking Found:");
                p.display();

                count++;

            } else {

                set.add(key);
            }
        }

        System.out.println("\n===== BOOKING SUMMARY =====");

        System.out.println("Total Appointments: " +
                           patients.length);

        System.out.println("Double Bookings: " + count);

        System.out.println("Unique Bookings: " +
                           (patients.length - count));

        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("HashSet Time: O(n) average");
        System.out.println("HashSet Space: O(n)");

        System.out.println("List Scan Time: O(n^2)");
        System.out.println("List Scan Space: O(1)");
    }
}
Output:
Double Booking Found:
1001 Arun 2 09:35:40 10:00:00
Double Booking Found:
1006 Divya 3 10:00:20 11:15:00
Double Booking Found:
1021 Surya 3 10:50:45 14:30:00

===== BOOKING SUMMARY =====
Total Appointments: 30
Double Bookings: 3
Unique Bookings: 27

===== COMPLEXITY =====
HashSet Time: O(n) average
HashSet Space: O(n)
List Scan Time: O(n^2)
List Scan Space: O(1)
