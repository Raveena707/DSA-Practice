package _06_BinarySearchTree;

public class BinarySearchTree {

    // Node class
    static class Node {
        int data;
        Node left; // refrence variable
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    private Node root;

    // =========================
    // Insert
    // =========================
    public void insert(int data) {
        root = insert(root, data);
    }

    private Node insert(Node root, int data) {
        if (root == null) { //Base case
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        } 
        else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        return root;
    }
     // =========================
    // Search
    // =========================
    public boolean search(int data) {
        return search(root, data);
    }

    private boolean search(Node root, int data) {
        if (root == null) {
            return false;
        }

        if (root.data == data) {
            return true;
        }

        if (data < root.data) {
            return search(root.left, data);
        }

        return search(root.right, data);
    }

    // =========================
    // Delete
    // =========================
    public void delete(int data) {
        root = delete(root, data);
    }

    private Node delete(Node root, int data) {

        if (root == null) {
            return null;
        }

        if (data < root.data) {
            root.left = delete(root.left, data);
        } else if (data > root.data) {
            root.right = delete(root.right, data);
        } else {

            // Case 1 : No child
            if (root.left == null && root.right == null) {
                return null;
            }

            // Case 2 : One child
            if (root.left == null) {
                return root.right;
            }

            if (root.right == null) {
                return root.left;
            }

            // Case 3 : Two children
            Node successor = findMin(root.right);
            root.data = successor.data;
            root.right = delete(root.right, successor.data);
        }

        return root;
    }

    // =========================
    // Find Minimum
    // =========================
    public int findMin() {
        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }

        return findMin(root).data;
    }

    private Node findMin(Node root) {

        while (root.left != null) {
            root = root.left;
        }

        return root;
    }

    // =========================
    // Find Maximum
    // =========================
    public int findMax() {

        if (root == null) {
            throw new IllegalStateException("Tree is empty");
        }

        Node current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.data;
    }

    // =========================
    // Inorder
    // =========================
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // =========================
    // Preorder
    // =========================
    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // =========================
    // Postorder// =========================
    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(Node root) {

        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    // =========================
    // Height
    // =========================
    public int height() {
        return height(root);
    }

    private int height(Node root) {

        if (root == null) {
            return -1;
        }

        return Math.max(height(root.left), height(root.right)) + 1;
    }

    // =========================
    // Main
    // =========================
    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        bst.insert(50);
        bst.insert(30);
        bst.insert(70);
        bst.insert(20);
        bst.insert(40);
        bst.insert(60);
        bst.insert(80);

        System.out.println("Preorder:");
        bst.preorder();
        
        System.out.println("Inorder:");
        bst.inorder();

        System.out.println("Postorder:");
        bst.postorder();

        System.out.println("Search 40 : " + bst.search(40));
        System.out.println("Search 100 : " + bst.search(100));

        System.out.println("Min : " + bst.findMin());
        System.out.println("Max : " + bst.findMax());

        System.out.println("Height : " + bst.height());

        bst.delete(70);

        System.out.println("After deleting 70:");
        bst.inorder();
    }
}

    
        

