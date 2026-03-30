package Module13;

public class BSToperations {

    // Node structure
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    // 1. Insert into BST
    static Node insert(Node root, int key) {
        if (root == null)
            return new Node(key);

        if (key < root.data)
            root.left = insert(root.left, key);
        else if (key > root.data)
            root.right = insert(root.right, key);

        return root;
    }

    // 2. Search in BST
    static boolean search(Node root, int key) {
        if (root == null)
            return false;

        if (root.data == key)
            return true;
        else if (key < root.data)
            return search(root.left, key);
        else
            return search(root.right, key);
    }

    // 3. Find Minimum
    static int findMin(Node root) {
        if (root == null) {
            System.out.println("Tree is empty");
            return -1;
        }

        while (root.left != null)
            root = root.left;

        return root.data;
    }

    // 3. Find Maximum
    static int findMax(Node root) {
        if (root == null) {
            System.out.println("Tree is empty");
            return -1;
        }

        while (root.right != null)
            root = root.right;

        return root.data;
    }

    // 4. Delete a node
    static Node delete(Node root, int key) {
        if (root == null)
            return null;

        if (key < root.data) {
            root.left = delete(root.left, key);
        } else if (key > root.data) {
            root.right = delete(root.right, key);
        } else {
            // Node found

            // Case 1: No child
            if (root.left == null && root.right == null)
                return null;

            // Case 2: One child
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            // Case 3: Two children
            int minValue = findMin(root.right);
            root.data = minValue;
            root.right = delete(root.right, minValue);
        }

        return root;
    }

    // 5. Check if valid BST
    static boolean isBST(Node root, int min, int max) {
        if (root == null)
            return true;

        if (root.data <= min || root.data >= max)
            return false;

        return isBST(root.left, min, root.data) &&
                isBST(root.right, root.data, max);
    }

    // Inorder traversal (for checking)
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // Main method
    public static void main(String[] args) {

        Node root = null;

        // Insert elements
        int[] values = {50, 30, 70, 20, 40, 60, 80};
        for (int val : values) {
            root = insert(root, val);
        }

        // Display tree
        System.out.print("Inorder Traversal: ");
        inorder(root);

        // Search
        int key = 40;
        System.out.println("\nSearch " + key + ": " + search(root, key));

        // Min & Max
        System.out.println("Minimum: " + findMin(root));
        System.out.println("Maximum: " + findMax(root));

        // Delete
        root = delete(root, 30);
        System.out.print("After Deletion (30): ");
        inorder(root);

        // Check BST
        boolean valid = isBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.println("\nIs valid BST: " + valid);
    }
}
