class Solution {
    int dx = 0,dy = 0,px = 0,py = 0;
    public void isPresent(TreeNode root,int depth,int x,int y){
        depth += 1;
        if(root == null || (root.left == null && root.right == null)) return;
        isPresent(root.left,depth,x,y);
        depth -= 1;
        if(root.left != null && root.left.val == x) {
            dx = depth+1;
            px = root.val;
        }
        else if(root.left != null && root.left.val == y) {
            dy = depth+1;
            py = root.val;
        }
        depth += 1;
        isPresent(root.right,depth,x,y); 
        depth -= 1;
        if(root.right != null && root.right.val == x) {
            dx = depth+1;
            px = root.val;
        }
        else if(root.right != null && root.right.val == y) {
            dy = depth+1;
            py = root.val;
        }
    }
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root == null || root.left == null && root.right == null) return false;
        isPresent(root, 0, x, y);
        if(px != py && dx == dy) return true;
        return false;
    }
}