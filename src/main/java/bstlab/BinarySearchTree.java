package bstlab;

import java.util.Vector;

public class BinarySearchTree {

    Node root;

    public BinarySearchTree() {
        root = null;
    }

    // insert into BST
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node current, int value) {
        if (current == null) {
            return new Node(value);
        }
        if (value < current.data) {
            current.left = insertRec(current.left, value);
        } else if (value > current.data) {
            current.right = insertRec(current.right, value);
        }
        // if equal, do nothing (avoid duplicates)
        return current;
    }

    // wrapper that lab wants: collect values between low and high
    public Vector<Integer> valuesInRange(int low, int high) {
        Vector<Integer> result = new Vector<>();
        collectInRange(root, low, high, result);
        return result;
    }

    // recursive helper that avoids unnecessary work
    private void collectInRange(Node node, int low, int high, Vector<Integer> out) {
        if (node == null) {
            return;
        }

        // Only go left if something there could be > low
        if (node.data > low) {
            collectInRange(node.left, low, high, out);
        }

        // Add this value if it is strictly between low and high
        if (node.data > low && node.data < high) {
            out.add(node.data);
        }

        // Only go right if something there could be < high
        if (node.data < high) {
            collectInRange(node.right, low, high, out);
        }
    }
}