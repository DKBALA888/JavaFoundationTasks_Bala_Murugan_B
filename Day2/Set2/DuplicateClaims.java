package Day2_Set2;

import java.util.HashSet;
import java.util.Locale;

public class DuplicateClaims {

    static class Claim {

        int claimId;
        String policyNumber;
        String incidentDate;

        Claim(int claimId, String policyNumber,
              String incidentDate) {

            this.claimId = claimId;
            this.policyNumber = policyNumber;
            this.incidentDate = incidentDate;
        }

        public void display() {

            System.out.println(claimId + " | " +
                               policyNumber + " | " +
                               incidentDate);
        }
    }


    public static String normalize(String value) {

        return value.replaceAll("\\s+", "")
                    .toUpperCase(Locale.ROOT);
    }


    public static void detectDuplicates(Claim[] claims) {

        HashSet<String> set = new HashSet<>();

        int count = 0;

        if (claims.length == 0) {

            System.out.println("No Claims Available");
        }

        for (Claim c : claims) {

            String key = normalize(c.policyNumber) +
                         "|" +
                         normalize(c.incidentDate);

            if (set.contains(key)) {

                System.out.println("Duplicate Claim Found:");

                c.display();

                count++;

            } else {

                set.add(key);
            }
        }

        System.out.println("Total Claims: " +
                           claims.length);

        System.out.println("Duplicate Claims: " + count);

        System.out.println("Unique Claims: " +
                           set.size());
    }

    public static void main(String[] args) {

        Claim[] claims = {

            new Claim(1001, "POL101", "2026-12-01"),
            new Claim(1002, "POL102", "2026-12-02"),
            new Claim(1003, "POL103", "2026-12-03"),
            new Claim(1004, "POL104", "2026-12-04"),
            new Claim(1005, "POL105", "2026-12-05"),

            new Claim(1006, "pol101", "2026-12-01"),
            new Claim(1007, "POL 102", "2026-12-02"),
            new Claim(1008, " POL103 ", "2026-12-03"),

            new Claim(1009, "POL106", "2026-12-06"),
            new Claim(1010, "POL107", "2026-12-07"),
            new Claim(1011, "POL108", "2026-12-08"),
            new Claim(1012, "POL109", "2026-12-09"),
            new Claim(1013, "POL110", "2026-12-10"),

            new Claim(1014, "POL101", "2026-12-11"),
            new Claim(1015, "pol 105", "2026-12-05")
        };

        System.out.println("===== DUPLICATE DETECTION =====");

        detectDuplicates(claims);


        System.out.println("\n===== EMPTY INPUT TEST =====");

        Claim[] empty = {};

        detectDuplicates(empty);


        System.out.println("\n===== HASH COLLISION TEST =====");

        String key1 = "AN|2026-12-01";
        String key2 = "C0|2026-12-01";

        System.out.println("Key 1: " + key1);
        System.out.println("Key 2: " + key2);

        System.out.println("Hash Codes Match: " +
                         (key1.hashCode() == key2.hashCode()));

        System.out.println("Keys Equal: " +
                           key1.equals(key2));

        HashSet<String> collisionTest = new HashSet<>();

        collisionTest.add(key1);
        collisionTest.add(key2);

        System.out.println("HashSet Size: " +
                           collisionTest.size());


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("HashSet Average Time: O(n)");

        System.out.println("HashSet Space: O(n)");

        System.out.println("Nested List Scan Time: O(n^2)");
    }
}
Output:
===== DUPLICATE DETECTION =====
Duplicate Claim Found:
1006 | pol101 | 2026-12-01
Duplicate Claim Found:
1007 | POL 102 | 2026-12-02
Duplicate Claim Found:
1008 |  POL103  | 2026-12-03
Duplicate Claim Found:
1015 | pol 105 | 2026-12-05
Total Claims: 15
Duplicate Claims: 4
Unique Claims: 11

===== EMPTY INPUT TEST =====
No Claims Available
Total Claims: 0
Duplicate Claims: 0
Unique Claims: 0

===== HASH COLLISION TEST =====
Key 1: AN|2026-12-01
Key 2: C0|2026-12-01
Hash Codes Match: false
Keys Equal: false
HashSet Size: 2

===== COMPLEXITY =====
HashSet Average Time: O(n)
HashSet Space: O(n)
Nested List Scan Time: O(n^2)
