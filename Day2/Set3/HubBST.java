package Day2_Set3;

import java.util.Arrays;

public class HubBST {

    static class Node {

        int hubCode;
        Node left;
        Node right;

        Node(int hubCode) {

            this.hubCode = hubCode;
            this.left = null;
            this.right = null;
        }
    }

    Node root = null;


    public Node insert(Node root, int hubCode) {

        if (root == null) {

            return new Node(hubCode);
        }

        if (hubCode < root.hubCode) {

            root.left = insert(root.left, hubCode);

        } else if (hubCode > root.hubCode) {

            root.right = insert(root.right, hubCode);
        }

        return root;
    }


    public boolean search(Node root, int hubCode) {

        if (root == null) {

            return false;
        }

        if (root.hubCode == hubCode) {

            return true;
        }

        if (hubCode < root.hubCode) {

            return search(root.left, hubCode);

        } else {

            return search(root.right, hubCode);
        }
    }


    public int height(Node root) {

        if (root == null) {

            return -1;
        }

        int leftHeight = height(root.left);

        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }


    public void inorder(Node root) {

        if (root == null) {

            return;
        }

        inorder(root.left);

        System.out.print(root.hubCode + " ");

        inorder(root.right);
    }


    public int searchComparisons(Node root, int hubCode) {

        int count = 0;

        while (root != null) {

            count++;

            if (root.hubCode == hubCode) {

                break;
            }

            if (hubCode < root.hubCode) {

                root = root.left;

            } else {

                root = root.right;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] hubs = {

            108, 104, 112,
            102, 106, 110, 114,
            101, 103, 105, 107,
            109, 111, 113, 115
        };

        HubBST normal = new HubBST();

        for (int hub : hubs) {

            normal.root = normal.insert(normal.root, hub);
        }

        System.out.println("===== NORMAL INSERTION =====");

        System.out.println("Total Hubs: " + hubs.length);

        System.out.println("Tree Height: " +
                           normal.height(normal.root));

        System.out.println("Inorder Traversal:");

        normal.inorder(normal.root);

        System.out.println("\n\n===== SEARCH TEST =====");

        System.out.println("Search Hub 106: " +
                           normal.search(normal.root, 106));

        System.out.println("Search Hub 120: " +
                           normal.search(normal.root, 120));

        // Create BST using sorted input

        int[] sortedHubs = hubs.clone();

        Arrays.sort(sortedHubs);

        HubBST sorted = new HubBST();

        for (int hub : sortedHubs) {

            sorted.root = sorted.insert(sorted.root, hub);
        }

        System.out.println("\n===== SORTED INSERTION =====");

        System.out.println("Total Hubs: " + sortedHubs.length);

        System.out.println("Tree Height: " +
                           sorted.height(sorted.root));

        System.out.println("\n===== COMPARISON =====");

        System.out.println("Normal BST Height: " +
                           normal.height(normal.root));

        System.out.println("Sorted BST Height: " +
                           sorted.height(sorted.root));

        int target = 115;

        System.out.println("Searching Hub: " + target);

        System.out.println("Normal BST Comparisons: " +
                    normal.searchComparisons(normal.root, target));

        System.out.println("Sorted BST Comparisons: " +
                    sorted.searchComparisons(sorted.root, target));

        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Average Search: O(log n)");

        System.out.println("Worst Case Search: O(n)");

        System.out.println("Average Insertion: O(log n)");

        System.out.println("Worst Case Insertion: O(n)");

        System.out.println("Height Calculation: O(n)");
    }
}
Output:
===== NORMAL INSERTION =====
Total Hubs: 15
Tree Height: 3
Inorder Traversal:
101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 

===== SEARCH TEST =====
Search Hub 106: true
Search Hub 120: false

===== SORTED INSERTION =====
Total Hubs: 15
Tree Height: 14

===== COMPARISON =====
Normal BST Height: 3
Sorted BST Height: 14
Searching Hub: 115
Normal BST Comparisons: 4
Sorted BST Comparisons: 15

===== COMPLEXITY =====
Average Search: O(log n)
Worst Case Search: O(n)
Average Insertion: O(log n)
Worst Case Insertion: O(n)
Height Calculation: O(n)
