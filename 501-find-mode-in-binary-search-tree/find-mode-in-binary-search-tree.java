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
    HashMap<Integer,Integer>map=new HashMap<>();
    public void dfs(TreeNode root){
       if(root==null)return;
       map.put(root.val,map.getOrDefault(root.val,0)+1);
       dfs(root.left);
       dfs(root.right);
    }
    public int[] findMode(TreeNode root) {
        dfs(root);
        int max=0;
        List<Integer> ans=new ArrayList<>();
        for(int key:map.keySet()){
            max=Math.max(max,map.get(key));
        }
        for(int key:map.keySet()){
            if(map.get(key)==max){
                ans.add(key);
            }
        }
        return ans.stream().mapToInt(i->i).toArray();
    }
}