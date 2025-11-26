package bstlab;

import java.util.Scanner;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {

        BinarySearchTree bst = new BinarySearchTree();

        // build the example tree from the handout
        int[] values = {50, 25, 80, 10, 30, 60, 90, 15, 70, 95};
        for (int v : values) {
            bst.insert(v);
        }

        Scanner in = new Scanner(System.in);

        System.out.print("Enter low: ");
        int low = in.nextInt();

        System.out.print("Enter high: ");
        int high = in.nextInt();

        Vector<Integer> ans = bst.valuesInRange(low, high);

        System.out.println("Values strictly between " + low + " and " + high + ": " + ans);
    }
}