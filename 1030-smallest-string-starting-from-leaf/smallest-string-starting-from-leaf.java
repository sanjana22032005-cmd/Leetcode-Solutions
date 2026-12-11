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
    String ans=null;
    StringBuilder path=new StringBuilder();
    public void dfs(TreeNode root){
        if(root==null) return;
        path.append((char)('a'+root.val));
        if(root.left==null&&root.right==null){
            String s=path.reverse().toString();
            path.reverse();
            if(ans==null||s.compareTo(ans)<0){
                ans=s;
            }
        }
        dfs(root.left);
        dfs(root.right);
        path.deleteCharAt(path.length()-1);
    }
    public String smallestFromLeaf(TreeNode root) {
        dfs(root);
        return ans;
    }
}