/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    List<Integer> ans = new ArrayList<>(); 
    int level = 0; 
    public void goRight(TreeNode root, int curLevel){
        if(level < curLevel){
            ans.add(root.val);
            level++;
        }
        if(root.right != null) goRight(root.right, curLevel+1);
        if(root.left != null) goRight(root.left, curLevel+1);
    }

    public List<Integer> rightSideView(TreeNode root) {
        
        if(root == null) return ans; 
        goRight(root, 1);

        return ans; 
    }
}