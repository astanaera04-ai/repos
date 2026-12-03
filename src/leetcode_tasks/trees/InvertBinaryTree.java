package leetcode_tasks.trees;

import java.util.List;

// LeetCode 226. Invert Binary Tree (Easy)
// https://leetcode.com/problems/invert-binary-tree/
// Ағашты айнадағыдай аудару: әр түйіннің сол және оң балаларын ауыстыру.
// Идея: рекурсия. Уақыт O(n).
public class InvertBinaryTree {
    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;
        TreeNode left = invertTree(root.left);
        root.left = invertTree(root.right);
        root.right = left;
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = invertTree(TreeNode.of(4, 2, 7, 1, 3, 6, 9));
        List<List<Integer>> levels = BinaryTreeLevelOrderTraversal.levelOrder(root);
        System.out.println(levels); // [[4], [7, 2], [9, 6, 3, 1]]
    }
}
