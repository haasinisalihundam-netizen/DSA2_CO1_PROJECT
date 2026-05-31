import java.util.*;

public class MediFlowBSTAVL {

    // ==========================
    // BST NODE
    // ==========================
    static class BSTNode {
        int key;
        BSTNode left, right;

        BSTNode(int key) {
            this.key = key;
        }
    }

    // ==========================
    // AVL NODE
    // ==========================
    static class AVLNode {
        int key;
        AVLNode left, right;
        int height = 1;

        AVLNode(int key) {
            this.key = key;
        }
    }

    // ==========================
    // PART A - PLAIN BST
    // ==========================

    static BSTNode insertBST(BSTNode root, int key) {
        if (root == null)
            return new BSTNode(key);

        if (key < root.key)
            root.left = insertBST(root.left, key);
        else
            root.right = insertBST(root.right, key);

        return root;
    }

    static int bstHeight(BSTNode root) {
        if (root == null)
            return -1; // edges based height

        return 1 + Math.max(bstHeight(root.left), bstHeight(root.right));
    }

    static BSTNode deleteBST(BSTNode root, int key) {
        if (root == null)
            return null;

        if (key < root.key)
            root.left = deleteBST(root.left, key);
        else if (key > root.key)
            root.right = deleteBST(root.right, key);
        else {

            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;

            BSTNode successor = minBST(root.right);
            root.key = successor.key;
            root.right = deleteBST(root.right, successor.key);
        }

        return root;
    }

    static BSTNode minBST(BSTNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // ==========================
    // PART B - AVL TREE
    // ==========================

    static int height(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    static int balance(AVLNode n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    static void updateHeight(AVLNode n) {
        if (n != null) {
            n.height = 1 + Math.max(height(n.left), height(n.right));
        }
    }

    // TODO 1 - rotateRight
    static AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        x.right = y;
        y.left = T2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    // TODO 2 - rotateLeft
    static AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        y.left = x;
        x.right = T2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // TODO 3 - insert
    static AVLNode insert(AVLNode node, int key) {

        // Standard BST insert
        if (node == null)
            return new AVLNode(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        updateHeight(node);

        int balance = balance(node);

        // LL Case
        if (balance > 1 && key < node.left.key) {
            System.out.println("LL Rotation at node " + node.key);
            return rotateRight(node);
        }

        // RR Case
        if (balance < -1 && key > node.right.key) {
            System.out.println("RR Rotation at node " + node.key);
            return rotateLeft(node);
        }

        // LR Case
        if (balance > 1 && key > node.left.key) {
            System.out.println("LR Rotation at node " + node.key);
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RL Case
        if (balance < -1 && key < node.right.key) {
            System.out.println("RL Rotation at node " + node.key);
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    static AVLNode deleteAVL(AVLNode root, int key) {
        if (root == null)
            return null;

        if (key < root.key)
            root.left = deleteAVL(root.left, key);
        else if (key > root.key)
            root.right = deleteAVL(root.right, key);
        else {

            if (root.left == null || root.right == null) {
                AVLNode temp = (root.left != null) ? root.left : root.right;

                if (temp == null) {
                    root = null;
                } else {
                    root = temp;
                }
            } else {
                AVLNode temp = minAVL(root.right);
                root.key = temp.key;
                root.right = deleteAVL(root.right, temp.key);
            }
        }

        if (root == null)
            return null;

        updateHeight(root);

        int balance = balance(root);

        // LL
        if (balance > 1 && balance(root.left) >= 0) {
            System.out.println("Deletion caused LL rotation at " + root.key);
            return rotateRight(root);
        }

        // LR
        if (balance > 1 && balance(root.left) < 0) {
            System.out.println("Deletion caused LR rotation at " + root.key);
            root.left = rotateLeft(root.left);
            return rotateRight(root);
        }

        // RR
        if (balance < -1 && balance(root.right) <= 0) {
            System.out.println("Deletion caused RR rotation at " + root.key);
            return rotateLeft(root);
        }

        // RL
        if (balance < -1 && balance(root.right) > 0) {
            System.out.println("Deletion caused RL rotation at " + root.key);
            root.right = rotateRight(root.right);
            return rotateLeft(root);
        }

        return root;
    }

    static AVLNode minAVL(AVLNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    static int avlHeight(AVLNode root) {
        if (root == null)
            return -1;

        return 1 + Math.max(avlHeight(root.left), avlHeight(root.right));
    }

    // ==========================
    // TREE PRINTING
    // ==========================

    static void printTree(Object node, String indent, boolean last) {

        if (node == null)
            return;

        System.out.print(indent);

        if (last) {
            System.out.print("R----");
            indent += "     ";
        } else {
            System.out.print("L----");
            indent += "|    ";
        }

        int value;

        if (node instanceof BSTNode) {
            BSTNode n = (BSTNode) node;
            value = n.key;
            System.out.println(value);
            printTree(n.left, indent, false);
            printTree(n.right, indent, true);
        } else {
            AVLNode n = (AVLNode) node;
            value = n.key;
            System.out.println(value);
            printTree(n.left, indent, false);
            printTree(n.right, indent, true);
        }
    }

    // ==========================
    // MAIN
    // ==========================

    public static void main(String[] args) {

        int[] ids = {20, 30, 35, 40, 45, 50, 60, 65, 70, 75, 80, 85, 90};

        // ===================================
        // PART A - BST
        // ===================================
        System.out.println("========== PART A ==========");

        BSTNode bstRoot = null;

        for (int id : ids) {
            bstRoot = insertBST(bstRoot, id);
        }

        System.out.println("\nPlain BST:");
        printTree(bstRoot, "", true);

        int bstHeight = bstHeight(bstRoot);

        System.out.println("\nBST Height (edges): " + bstHeight);

        long worstCaseTimeNs = (bstHeight + 1) * 200L;
        double worstCaseMs = worstCaseTimeNs / 1_000_000.0;

        System.out.println("\nWorst-case lookup time:");
        System.out.println((bstHeight + 1) + " hops × 200 ns = "
                + worstCaseTimeNs + " ns");

        if (worstCaseTimeNs < 5_000_000) {
            System.out.println("SLA MET (under 5 ms)");
        } else {
            System.out.println("SLA VIOLATED");
        }

        System.out.println("\nReason:");
        System.out.println(
                "Insertion order is nearly sorted, so plain BST becomes right-skewed like a linked list.");

        // ===================================
        // PART B - AVL
        // ===================================
        System.out.println("\n========== PART B ==========");

        AVLNode avlRoot = null;

        for (int id : ids) {
            avlRoot = insert(avlRoot, id);
        }

        System.out.println("\nFinal AVL Tree:");
        printTree(avlRoot, "", true);

        System.out.println("\nAVL Height: " + avlHeight(avlRoot));

        // ===================================
        // PART C - DELETION
        // ===================================
        System.out.println("\n========== PART C ==========");

        int[] deletions = {30, 70, 50};

        for (int d : deletions) {
            System.out.println("\nDeleting " + d);
            avlRoot = deleteAVL(avlRoot, d);
        }

        System.out.println("\nFinal AVL after deletions:");
        printTree(avlRoot, "", true);

        int avlHeight = avlHeight(avlRoot);

        long avlTime = (avlHeight + 1) * 200L;

        double avlPercent = (avlTime / 5_000_000.0) * 100;

        // BST equivalent deletions
        for (int d : deletions) {
            bstRoot = deleteBST(bstRoot, d);
        }

        int bstHeightAfter = bstHeight(bstRoot);

        long bstTime = (bstHeightAfter + 1) * 200L;

        double bstPercent = (bstTime / 5_000_000.0) * 100;

        System.out.println("\nLookup Time Comparison");

        System.out.println("Post-delete AVL:");
        System.out.println("Height = " + avlHeight);
        System.out.println("Lookup time = " + avlTime + " ns");
        System.out.printf("Budget consumed = %.5f%%\n", avlPercent);

        System.out.println("\nPost-delete BST:");
        System.out.println("Height = " + bstHeightAfter);
        System.out.println("Lookup time = " + bstTime + " ns");
        System.out.printf("Budget consumed = %.5f%%\n", bstPercent);

        System.out.println("\nLargest structural change:");
        System.out.println(
                "Deleting 50 causes the largest structural change because it is an internal node near the center of the AVL tree and may require subtree rebalancing.");
    }
}