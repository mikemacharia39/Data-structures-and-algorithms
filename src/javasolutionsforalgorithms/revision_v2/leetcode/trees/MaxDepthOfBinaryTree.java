package javasolutionsforalgorithms.revision_v2.leetcode.trees;

/**
 * Maximum depth means the number of nodes along the longest path from the root node down to the farthest leaf node
 *               3
 *             /  \
 *            9    20
 *                /  \
 *               15   7
 * There are 2 possible paths:
 * 3->9 = depth 2
 * 3->20->15 = depth 3
 * 3->20->7 = depth 3
 *
 * Depth = 1 + Math.max(depth(left), depth(right))
 *
 * Base case is 0 because a node without any children has nothing.
 *
 * TIME COMPLEXITY:
 * Why O(N): Because our algorithm visits every node exactly once
 *
 * SPACE COMPLEXITY:
 * 0(H): This is where the recursion call stack comes into the picture.
 * Every recursive call occupies a stack frame containing the local variable and execution state.
 */
public class MaxDepthOfBinaryTree {
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        public TreeNode(int x) {
            val = x;
        }
    }

    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;

        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println("Maximum Depth is: " + maxDepth(root)); // expected 3
    }
}
