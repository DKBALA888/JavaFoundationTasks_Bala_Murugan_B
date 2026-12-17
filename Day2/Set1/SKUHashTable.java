package Day2_Set1;

import java.util.HashMap;
import java.util.Random;

public class SKUHashTable {


    static class Node {

        int sku;
        String product;
        Node next;

        Node(int sku, String product) {

            this.sku = sku;
            this.product = product;
            this.next = null;
        }
    }


    static class CustomHashTable {

        Node[] table;
        int capacity;

        CustomHashTable(int capacity) {

            this.capacity = capacity;
            table = new Node[capacity];
        }


        public int hash(int sku) {

            return sku % capacity;
        }


        public void put(int sku, String product) {

            int index = hash(sku);

            Node current = table[index];

            while (current != null) {

                if (current.sku == sku) {

                    current.product = product;
                    return;
                }

                current = current.next;
            }

            Node newNode = new Node(sku, product);

            newNode.next = table[index];

            table[index] = newNode;
        }


        public String get(int sku) {

            int index = hash(sku);

            Node current = table[index];

            while (current != null) {

                if (current.sku == sku) {

                    return current.product;
                }

                current = current.next;
            }

            return null;
        }


        public void display() {

            for (int i = 0; i < capacity; i++) {

                System.out.print("Index " + i + ": ");

                Node current = table[i];

                while (current != null) {

                    System.out.print(
                        "[" + current.sku + ", " +
                        current.product + "] -> "
                    );

                    current = current.next;
                }

                System.out.println("null");
            }
        }
    }

    public static void main(String[] args) {


        System.out.println("===== CUSTOM HASH TABLE =====");

        CustomHashTable demo = new CustomHashTable(5);

        demo.put(1001, "Laptop");
        demo.put(1002, "Mobile");
        demo.put(1006, "Keyboard");
        demo.put(1003, "Mouse");
        demo.put(1004, "Monitor");

        demo.display();

        System.out.println("\nSearch SKU 1001: " +
                           demo.get(1001));

        System.out.println("Search SKU 1006: " +
                           demo.get(1006));

        System.out.println("Search SKU 9999: " +
                           demo.get(9999));


        int n = 100000;

        CustomHashTable custom =
                new CustomHashTable(65536);

        HashMap<Integer, String> builtin =
                new HashMap<>();

        for (int i = 0; i < n; i++) {

            int sku = 1001 + i;

            String product = "Product " + sku;

            custom.put(sku, product);

            builtin.put(sku, product);
        }


        int[] targets = new int[100000];

        Random random = new Random(42);

        for (int i = 0; i < targets.length; i++) {

            targets[i] = 1001 + random.nextInt(n);
        }


        for (int target : targets) {

            custom.get(target);
            builtin.get(target);
        }


        int customFound = 0;

        long start = System.nanoTime();

        for (int target : targets) {

            if (custom.get(target) != null) {

                customFound++;
            }
        }

        long customTime = System.nanoTime() - start;


        int builtInFound = 0;

        start = System.nanoTime();

        for (int target : targets) {

            if (builtin.get(target) != null) {

                builtInFound++;
            }
        }

        long builtInTime = System.nanoTime() - start;


        System.out.println("\n===== BENCHMARK =====");

        System.out.println("Total SKUs: " + n);

        System.out.println("Total Lookups: " +
                           targets.length);

        System.out.println("\nCustom Hash Table:");

        System.out.println("Products Found: " +
                           customFound);

        System.out.println("Execution Time: " +
                           customTime + " ns");

        System.out.println("Execution Time: " +
                           customTime / 1000000.0 + " ms");

        System.out.println("\nBuilt-in HashMap:");

        System.out.println("Products Found: " +
                           builtInFound);

        System.out.println("Execution Time: " +
                           builtInTime + " ns");

        System.out.println("Execution Time: " +
                           builtInTime / 1000000.0 + " ms");

        System.out.println("\n===== COMPARISON =====");

        System.out.println("Found Counts Match: " +
                           (customFound == builtInFound));

        System.out.println("Custom Average Lookup: " +
                           (double) customTime / targets.length +
                           " ns");

        System.out.println("Built-in Average Lookup: " +
                           (double) builtInTime / targets.length +
                           " ns");

        System.out.println("Average Time Complexity: O(1)");

        System.out.println("Space Complexity: O(n)");
    }
}
Output:
===== CUSTOM HASH TABLE =====
Index 0: null
Index 1: [1006, Keyboard] -> [1001, Laptop] -> null
Index 2: [1002, Mobile] -> null
Index 3: [1003, Mouse] -> null
Index 4: [1004, Monitor] -> null

Search SKU 1001: Laptop
Search SKU 1006: Keyboard
Search SKU 9999: null

===== BENCHMARK =====
Total SKUs: 100000
Total Lookups: 100000

Custom Hash Table:
Products Found: 100000
Execution Time: 4826000 ns
Execution Time: 4.826 ms

Built-in HashMap:
Products Found: 100000
Execution Time: 9503900 ns
Execution Time: 9.5039 ms

===== COMPARISON =====
Found Counts Match: true
Custom Average Lookup: 48.26 ns
Built-in Average Lookup: 95.039 ns
Average Time Complexity: O(1)
Space Complexity: O(n)
