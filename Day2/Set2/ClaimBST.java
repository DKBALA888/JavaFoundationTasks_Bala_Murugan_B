package Day2_Set2;

public class ClaimBST {

    static class Node {

        int claimId;
        Node left;
        Node right;

        Node(int claimId) {

            this.claimId = claimId;
            this.left = null;
            this.right = null;
        }
    }

    Node root = null;


    public Node insert(Node root, int claimId) {

        if (root == null) {

            return new Node(claimId);
        }

        if (claimId < root.claimId) {

            root.left = insert(root.left, claimId);

        } else if (claimId > root.claimId) {

            root.right = insert(root.right, claimId);

        } else {

            System.out.println("Duplicate Claim ID: " + claimId);
        }

        return root;
    }


    public boolean search(Node root, int claimId) {

        if (root == null) {

            return false;
        }

        if (root.claimId == claimId) {

            return true;
        }

        if (claimId < root.claimId) {

            return search(root.left, claimId);

        } else {

            return search(root.right, claimId);
        }
    }


    public void inorder(Node root) {

        if (root == null) {

            return;
        }

        inorder(root.left);

        System.out.print(root.claimId + " ");

        inorder(root.right);
    }


    public void preorder(Node root) {

        if (root == null) {

            return;
        }

        System.out.print(root.claimId + " ");

        preorder(root.left);

        preorder(root.right);
    }


    public void postorder(Node root) {

        if (root == null) {

            return;
        }

        postorder(root.left);

        postorder(root.right);

        System.out.print(root.claimId + " ");
    }

    public static void main(String[] args) {

        ClaimBST tree = new ClaimBST();

        int[] claims = {

            1008, 1004, 1012,
            1002, 1006, 1010, 1014,
            1001, 1003, 1005, 1007,
            1009, 1011, 1013, 1015
        };

        for (int claim : claims) {

            tree.root = tree.insert(tree.root, claim);
        }

        System.out.println("Total Claims: " + claims.length);

        System.out.println("\n===== INORDER =====");

        tree.inorder(tree.root);

        System.out.println("\n\n===== PREORDER =====");

        tree.preorder(tree.root);

        System.out.println("\n\n===== POSTORDER =====");

        tree.postorder(tree.root);


        System.out.println("\n\n===== SEARCH TEST =====");

        System.out.println("Search 1006: " +
                           tree.search(tree.root, 1006));

        System.out.println("Search 1020: " +
                           tree.search(tree.root, 1020));


        System.out.println("\n===== DUPLICATE TEST =====");

        tree.root = tree.insert(tree.root, 1006);

        System.out.println("Inorder After Duplicate Insertion:");

        tree.inorder(tree.root);


        System.out.println("\n\n===== EMPTY INPUT TEST =====");

        ClaimBST emptyTree = new ClaimBST();

        System.out.println("Search 1001: " +
                           emptyTree.search(emptyTree.root, 1001));

        if (emptyTree.root == null) {

            System.out.println("Tree is Empty");
        }


        System.out.println("\n===== COMPLEXITY =====");

        System.out.println("Average Insertion: O(log n)");

        System.out.println("Average Search: O(log n)");

        System.out.println("Worst Case Search: O(n)");

        System.out.println("Traversal: O(n)");

        System.out.println("Tree Storage: O(n)");
    }
}
Output:
Total Claims: 15

===== INORDER =====
1001 1002 1003 1004 1005 1006 1007 1008 1009 1010 1011 1012 1013 1014 1015 

===== PREORDER =====
1008 1004 1002 1001 1003 1006 1005 1007 1012 1010 1009 1011 1014 1013 1015 

===== POSTORDER =====
1001 1003 1002 1005 1007 1006 1004 1009 1011 1010 1013 1015 1014 1012 1008 

===== SEARCH TEST =====
Search 1006: true
Search 1020: false

===== DUPLICATE TEST =====
Duplicate Claim ID: 1006
Inorder After Duplicate Insertion:
1001 1002 1003 1004 1005 1006 1007 1008 1009 1010 1011 1012 1013 1014 1015 

===== EMPTY INPUT TEST =====
Search 1001: false
Tree is Empty

===== COMPLEXITY =====
Average Insertion: O(log n)
Average Search: O(log n)
Worst Case Search: O(n)
Traversal: O(n)
Tree Storage: O(n)
