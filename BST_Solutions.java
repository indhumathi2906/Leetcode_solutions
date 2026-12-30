import java.util.*;

/**
 * Combined Master Java File: Binary Search Trees & Iterators Series
 * Covers LC 230 (Kth Smallest), LC 450 (Delete Node in a BST),
 * LC 173 (BST Iterator), LC 669 (Trim a BST), and LC 95 (Unique BSTs II).
 */
public class BST_Solutions {

    public static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // 1. LC 230: Kth Smallest Element in a BST
    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1;
    }

    // 2. LC 450: Delete Node in a BST
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) root.left = deleteNode(root.left, key);
        else if (key > root.val) root.right = deleteNode(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode succ = root.right;
            while (succ.left != null) succ = succ.left;
            root.val = succ.val;
            root.right = deleteNode(root.right, succ.val);
        }
        return root;
    }

    // 3. LC 173: BST Iterator
    public static class BSTIterator {
        private final Deque<TreeNode> st = new ArrayDeque<>();

        public BSTIterator(TreeNode root) {
            pushLeft(root);
        }

        private void pushLeft(TreeNode n) {
            while (n != null) {
                st.push(n);
                n = n.left;
            }
        }

        public boolean hasNext() {
            return !st.isEmpty();
        }

        public int next() {
            TreeNode top = st.pop();
            pushLeft(top.right);
            return top.val;
        }
    }

    // 4. LC 669: Trim a Binary Search Tree
    public static TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null) return null;
        if (root.val < low) return trimBST(root.right, low, high);
        if (root.val > high) return trimBST(root.left, low, high);
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }

    // 5. LC 95: Unique Binary Search Trees II
    public static List<TreeNode> generateTrees(int n) {
        if (n <= 0) return Collections.emptyList();
        return build(1, n);
    }

    private static List<TreeNode> build(int lo, int hi) {
        if (lo > hi) return Collections.singletonList(null);
        List<TreeNode> out = new ArrayList<>();
        for (int r = lo; r <= hi; r++) {
            for (TreeNode l : build(lo, r - 1)) {
                for (TreeNode ri : build(r + 1, hi)) {
                    TreeNode root = new TreeNode(r);
                    root.left = l;
                    root.right = ri;
                    out.add(root);
                }
            }
        }
        return out;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        System.out.println("Kth Smallest (k=2): " + kthSmallest(root, 2));
        root = deleteNode(root, 3);
        BSTIterator it = new BSTIterator(trimBST(root, 2, 5));
        List<Integer> vals = new ArrayList<>();
        while (it.hasNext()) vals.add(it.next());
        System.out.println("After Delete(3) & Trim[2..5]: " + vals);
        System.out.println("Unique BSTs(3) count: " + generateTrees(3).size());
    }
}
