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
    public TreeNode fun(int low,int high,int[] nums){
        if(low>high){
            return null;
        }
        int mid=low+(high-low)/2;
        TreeNode node=new TreeNode(nums[mid]);
        node.left=fun(low,mid-1,nums);
        node.right=fun(mid+1,high,nums);
        return node;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        return fun(0,nums.length-1,nums);
    }
}