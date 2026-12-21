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
    void dfs(TreeNode root,List<Integer> in){
        if(root==null){
            in.add(null);
            return;
        }
        dfs(root.left,in);
        dfs(root.right,in);
        in.add(root.val);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        List<Integer> in1 = new ArrayList<>();
        List<Integer> in2 = new ArrayList<>();
        dfs(p,in1);
        dfs(q,in2);
        System.out.println(in1.toString());
        System.out.println(in2.toString());
        return in1.equals(in2);
    }
}