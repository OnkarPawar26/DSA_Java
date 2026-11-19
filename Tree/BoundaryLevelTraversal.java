import java.util.*;

class Node {
    int val;
    Node left;
    Node right;

    Node(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class BoundaryLevelTraversal {
    Node root;

    public static boolean isLeaf(Node root) {
        if (root == null) {
            return false;
        }
        return root.left == null && root.right == null;
    }

    public static void leftSide(Node root, List<Integer> res) {
        if (root == null || isLeaf(root)) {
            return;
        }
        res.add(root.val);

        if (root.left != null) {
            leftSide(root.left, res);
        } else {
            leftSide(root.right, res);
        }
    }

    public static void rightSide(Node root, List<Integer> res) {
        if (root == null || isLeaf(root)) {
            return;
        }

        if (root.right != null) {
            rightSide(root.right, res);
        } else {
            rightSide(root.left, res);
        }

        // Add AFTER recursion so right boundary is added bottom-up
        res.add(root.val);
    }

    public static void leaves(Node root, List<Integer> res) {
        if (root == null) { // Required null guard
            return;
        }
        if (isLeaf(root)) {
            res.add(root.val);
            return;
        }
        leaves(root.left, res);
        leaves(root.right, res);
    }

    public static void main(String[] args) {
        BoundaryLevelTraversal tree = new BoundaryLevelTraversal();

        // Level 0
        tree.root = new Node(5);

        // Level 1
        tree.root.left = new Node(4);
        tree.root.right = new Node(8);

        // Level 2
        tree.root.left.left = new Node(11);
        tree.root.right.left = new Node(13);
        tree.root.right.right = new Node(4);

        // Level 3
        tree.root.left.left.left = new Node(7);
        tree.root.left.left.right = new Node(2);
        tree.root.right.right.right = new Node(1);

        List<Integer> res = new ArrayList<>();

        if (tree.root != null) {
            // 1. Add root only if it's not a leaf (leaves() will handle it if it is)
            if (!isLeaf(tree.root)) {
                res.add(tree.root.val);
            }
            // 2. Start from left and right children to avoid duplicating root
            leftSide(tree.root.left, res);
            leaves(tree.root, res);
            rightSide(tree.root.right, res);
        }

        System.out.println(res); // Output: [5, 4, 11, 7, 2, 13, 1, 4, 8]
    }
}
