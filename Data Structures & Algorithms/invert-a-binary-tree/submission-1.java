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
    public TreeNode invertTree(TreeNode root) {
        TreeNode finalroot = new TreeNode();
        if(root==null){
            return null;
        }

        if(root.left==null && root.right != null){
            TreeNode place = new TreeNode();
        place = root.right;
        root.right = root.left;
        root.left=place;
        invertTree(root.left);
        return root;
        }
        if(root.left != null && root.right == null){
            TreeNode place = new TreeNode();
        place = root.right;
        root.right = root.left;
        root.left=place;
        invertTree(root.right);
        return root;
        }

        
        
        if(root.left != null && root.right != null){
    TreeNode place = new TreeNode();
        place = root.right;
        root.right = root.left;
        root.left=place;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    } 
    return root;
        }        
}
