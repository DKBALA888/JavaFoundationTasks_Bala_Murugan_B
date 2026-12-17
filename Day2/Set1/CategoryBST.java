package Day2_Set1;

public class CategoryBST {

    static class Node {

        String category;
        Node left;
        Node right;

        Node(String category) {
            this.category = category;
            this.left = null;
            this.right = null;
        }
    }

    Node root = null;


    public Node insert(Node root, String category) {

        if (root == null) {
            return new Node(category);
        }

        if (category.compareTo(root.category) < 0) {

            root.left = insert(root.left, category);

        } else if (category.compareTo(root.category) > 0) {

            root.right = insert(root.right, category);
        }

        return root;
    }


    public boolean search(Node root, String category) {

        if (root == null) {
            return false;
        }

        if (root.category.equals(category)) {
            return true;
        }

        if (category.compareTo(root.category) < 0) {

            return search(root.left, category);

        } else {

            return search(root.right, category);
        }
    }


    public void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.category + " ");

        inorder(root.right);
    }


    public void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.category + " ");

        preorder(root.left);

        preorder(root.right);
    }


    public void postorder(Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);

        postorder(root.right);

        System.out.print(root.category + " ");
    }

    public static void main(String[] args) {

        CategoryBST tree = new CategoryBST();

        String[] categories = {

            "Grocery",
            "Clothing",
            "Kids",
            "Beauty",
            "Furniture",
            "Home",
            "Sports",
            "Automotive",
            "Books",
            "Electronics",
            "Garden",
            "Health",
            "Jewelry",
            "Shoes",
            "Toys"
        };

        for (String category : categories) {

            tree.root = tree.insert(tree.root, category);
        }

        System.out.println("Total Categories: " +
                           categories.length);

        System.out.println("\n===== INORDER =====");

        tree.inorder(tree.root);

        System.out.println("\n\n===== PREORDER =====");

        tree.preorder(tree.root);

        System.out.println("\n\n===== POSTORDER =====");

        tree.postorder(tree.root);

        System.out.println("\n\n===== SEARCH =====");

        String target = "Electronics";

        if (tree.search(tree.root, target)) {

            System.out.println(target + " Found");

        } else {

            System.out.println(target + " Not Found");
        }

        target = "Mobile";

        if (tree.search(tree.root, target)) {

            System.out.println(target + " Found");

        } else {

            System.out.println(target + " Not Found");
        }
    }
}
Output:
Total Categories: 15

===== INORDER =====
Automotive Beauty Books Clothing Electronics Furniture Garden Grocery Health Home Jewelry Kids Shoes Sports Toys 

===== PREORDER =====
Grocery Clothing Beauty Automotive Books Furniture Electronics Garden Kids Home Health Jewelry Sports Shoes Toys 

===== POSTORDER =====
Automotive Books Beauty Electronics Garden Furniture Clothing Health Jewelry Home Shoes Toys Sports Kids Grocery 

===== SEARCH =====
Electronics Found
Mobile Not Found
