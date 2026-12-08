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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
         Queue<TreeNode> q=new LinkedList<>();
        List<List<Integer>> res=new ArrayList<>();
        if(root==null){
            return new ArrayList<>();
        }
        q.offer(root);
        int leftright=1;
        while(!q.isEmpty()){
            int lvlsize=q.size();
            List<Integer> temp=new ArrayList<>(Collections.nCopies(lvlsize,0));
            int first=0;
            int last=lvlsize-1;
            while(lvlsize-->0){
                TreeNode t=q.peek();
                q.poll();
                if(leftright==1){
                    temp.set(first,t.val);
                    first++;
                }else{
                    temp.set(last,t.val);
                    last--;
                }
                if(t.left!=null){
                    q.offer(t.left);
                }
                if(t.right!=null){
                    q.offer(t.right);
                }
            }
            res.add(temp);
            leftright=1-leftright;
        }
        return res;
    }
}