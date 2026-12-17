package Day2_Set3;

import java.util.HashMap;
import java.util.HashSet;

public class ParcelHashMap {

    static class Parcel {

        String trackingNumber;
        String customer;
        String destination;

        Parcel(String trackingNumber, String customer,
               String destination) {

            this.trackingNumber = trackingNumber;
            this.customer = customer;
            this.destination = destination;
        }

        public void display() {

            System.out.println(trackingNumber + " | " +
                               customer + " | " +
                               destination);
        }
    }

    static class Scan {

        String trackingNumber;
        int hubCode;

        Scan(String trackingNumber, int hubCode) {

            this.trackingNumber = trackingNumber;
            this.hubCode = hubCode;
        }
    }

    public static void main(String[] args) {

        HashMap<String, Parcel> parcels = new HashMap<>();


        parcels.put("TR1001",
            new Parcel("TR1001", "Arun", "Chennai"));

        parcels.put("TR1002",
            new Parcel("TR1002", "Bala", "Coimbatore"));

        parcels.put("TR1003",
            new Parcel("TR1003", "Kumar", "Madurai"));

        parcels.put("TR1004",
            new Parcel("TR1004", "Ravi", "Tenkasi"));

        parcels.put("TR1005",
            new Parcel("TR1005", "Priya", "Trichy"));

        parcels.put("TR1006",
            new Parcel("TR1006", "Divya", "Salem"));

        parcels.put("TR1007",
            new Parcel("TR1007", "Karthik", "Erode"));

        parcels.put("TR1008",
            new Parcel("TR1008", "Meena", "Tirunelveli"));

        // Parcel Lookup

        System.out.println("===== PARCEL LOOKUP =====");

        System.out.println("Total Parcels: " +
                           parcels.size());

        String target = "TR1003";

        if (parcels.containsKey(target)) {

            System.out.println("Parcel Found:");

            parcels.get(target).display();

        } else {

            System.out.println("Parcel Not Found");
        }


        target = "TR9999";

        System.out.println("Search " + target + ": " +
                           parcels.containsKey(target));


        Scan[] scans = {

            new Scan("TR1001", 101),
            new Scan("TR1002", 102),
            new Scan("TR1003", 103),
            new Scan("TR1001", 104),
            new Scan("TR1004", 105),

            new Scan("TR1001", 101),
            new Scan("TR1005", 106),
            new Scan("TR1006", 107),
            new Scan("TR1002", 102),
            new Scan("TR1007", 108),

            new Scan("TR1008", 109),
            new Scan("TR1003", 110),
            new Scan("TR1003", 103),
            new Scan("TR1004", 106),
            new Scan("TR1005", 107)
        };

        HashSet<String> scanned = new HashSet<>();

        int duplicates = 0;

        System.out.println("\n===== PARCEL SCAN CHECK =====");

        for (Scan s : scans) {

            String key = s.trackingNumber + "|" +
                         s.hubCode;

            if (scanned.contains(key)) {

                System.out.println("Duplicate Scan: " +
                    s.trackingNumber + " at Hub " +
                    s.hubCode);

                duplicates++;

            } else {

                scanned.add(key);
            }
        }


        System.out.println("\n===== SCAN SUMMARY =====");

        System.out.println("Total Scans: " +
                           scans.length);

        System.out.println("Duplicate Scans: " +
                           duplicates);

        System.out.println("Unique Scans: " +
                           scanned.size());


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("HashMap Lookup: O(1) average");

        System.out.println("Duplicate Detection: O(n) average");

        System.out.println("Nested List Scan: O(n^2)");

        System.out.println("HashSet Space: O(n)");
    }
}
Output:
===== PARCEL LOOKUP =====
Total Parcels: 8
Parcel Found:
TR1003 | Kumar | Madurai
Search TR9999: false

===== PARCEL SCAN CHECK =====
Duplicate Scan: TR1001 at Hub 101
Duplicate Scan: TR1002 at Hub 102
Duplicate Scan: TR1003 at Hub 103

===== SCAN SUMMARY =====
Total Scans: 15
Duplicate Scans: 3
Unique Scans: 12

===== COMPLEXITY =====
HashMap Lookup: O(1) average
Duplicate Detection: O(n) average
Nested List Scan: O(n^2)
HashSet Space: O(n)
