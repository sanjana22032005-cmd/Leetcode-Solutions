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
    Stack<TreeNode> small=new Stack<>();
    void pushLeft(TreeNode node){
        while(node!=null){
            small.push(node);
            node=node.left;
        }
    }
    int getSmall(){
        TreeNode curr=small.pop();
        pushLeft(curr.right);
        return curr.val;
    }
    public int kthSmallest(TreeNode root, int k) {
        pushLeft(root);
        int smallest=0;
        while(k-->0){
            smallest=getSmall();
        }
        return smallest;
    }
}