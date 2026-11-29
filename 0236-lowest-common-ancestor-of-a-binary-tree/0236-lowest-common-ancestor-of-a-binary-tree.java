/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        
        //we have to in depth of left and right subtree so we using DFS- recursion
        //base case
        if(root==null || root == p || root == q){
            return root;
        }

        //search the left side
        TreeNode left = lowestCommonAncestor(root.left, p, q);

        //search the right side
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        //if both left right are not null, root is LCA
        if(left!=null && right!=null){
            return root;
        }

        if(left!=null){
            return left;
        }

        return right;
    }
}