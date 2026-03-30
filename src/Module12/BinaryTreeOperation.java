package Module12;

public class BinaryTreeOperation {

    // Node structure
    static class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    // 1. Inorder Traversal (Left -> Root -> Right)
    static void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    // 2. Preorder Traversal (Root -> Left -> Right)
    static void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    // 3. Postorder Traversal (Left -> Right -> Root)
    static void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }

    // 4. Find Height of Tree
    static int height(Node root) {
        if (root == null)
            return -1; // use 0 if required by your syllabus

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    // 5. Count Total Nodes
    static int countNodes(Node root) {
        if (root == null)
            return 0;

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    // Main Method
    public static void main(String[] args) {

        // Creating Binary Tree
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        // Traversals
        System.out.print("Inorder Traversal: ");
        inorder(root);

        System.out.print("\nPreorder Traversal: ");
        preorder(root);

        System.out.print("\nPostorder Traversal: ");
        postorder(root);

        // Height
        System.out.println("\nHeight of Tree: " + height(root));

        // Node Count
        System.out.println("Total Number of Nodes: " + countNodes(root));
    }
}