class Solution {

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (subRoot == null) {
            return true;
        }

        if (root == null) {
            return false;
        }

        if (isSameTree(root, subRoot)) {
            return true;
        }

        if (isSubtree(root.left, subRoot) ||
            isSubtree(root.right, subRoot)) {
            return true;
        }

        return false;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        if (isSameTree(p.left, q.left) &&
            isSameTree(p.right, q.right)) {
            return true;
        }

        return false;
    }
}