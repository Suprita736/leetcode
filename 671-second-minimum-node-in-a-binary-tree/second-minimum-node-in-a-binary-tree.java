class Solution {
    int min = Integer.MAX_VALUE;
    int secmin = Integer.MAX_VALUE;
    int secmin1 = 0;
    public void findmin(TreeNode root){
        if(root == null) return;
        min = Math.min(min, root.val);
        findmin(root.left);
        findmin(root.right);
    }
    public void fix(TreeNode root, int min){
        if(root == null) return;
        if(root.val == min) root.val = -1;
        fix(root.left, min);
        fix(root.right, min);
    }
    public int fixmax(TreeNode root){
        if(root == null) return secmin;
        if(root.val != -1) secmin = Math.min(secmin, root.val);
        if(root.val == Integer.MAX_VALUE && secmin == Integer.MAX_VALUE) secmin1 = Integer.MAX_VALUE;
        if(secmin1 == Integer.MAX_VALUE && secmin != Integer.MAX_VALUE) secmin1 = 0;
        return Math.min(fixmax(root.left), fixmax(root.right));
    }
    public int findSecondMinimumValue(TreeNode root) {
        if(root == null) return -1;
        findmin(root);
        fix(root, min);
        int secMin = fixmax(root);
        if(secMin == Integer.MAX_VALUE && secmin1 == 0) return -1;
        return secMin;
    }
}