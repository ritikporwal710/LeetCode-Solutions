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
    int ans = 0; 
    public void countAll(TreeNode node, int val){
        if(node == null) return ; 
        if(node.val >= val) ans++;
        
        countAll(node.left, Math.max(node.val, val)); 
        countAll(node.right, Math.max(node.val, val)); 
    }
    public int goodNodes(TreeNode root) {
        int val = Integer.MIN_VALUE;
        countAll(root, val);
        return ans; 
    }
}