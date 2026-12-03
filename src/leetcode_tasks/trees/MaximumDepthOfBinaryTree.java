package leetcode_tasks.trees;

// LeetCode 104. Maximum Depth of Binary Tree (Easy)
// https://leetcode.com/problems/maximum-depth-of-binary-tree/
// Ағаштың ең үлкен тереңдігі (түбірден ең алыс жапыраққа дейінгі түйіндер саны).
// Идея: рекурсия — 1 + max(сол жақтың тереңдігі, оң жақтың тереңдігі). Уақыт O(n).
public class MaximumDepthOfBinaryTree {
    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        System.out.println(maxDepth(TreeNode.of(3, 9, 20, null, null, 15, 7))); // 3
        System.out.println(maxDepth(TreeNode.of(1, null, 2)));                  // 2
    }
}
