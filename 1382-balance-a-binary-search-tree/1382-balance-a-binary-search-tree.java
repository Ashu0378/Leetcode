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
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list=new ArrayList<>();

        helper(root,list);

        return balanced(list,0,list.size()-1);
    }
    public void helper(TreeNode node,List<Integer> list){
        if(node==null) return;
        helper(node.left,list);
        list.add(node.val);
        helper(node.right,list);
    }

    public TreeNode balanced(List<Integer> list,int st,int end){
        if(st>end) return null;
        int mid=(st+end)/2;
        TreeNode root=new TreeNode(list.get(mid));
        root.left=balanced(list,st,mid-1);
        root.right=balanced(list,mid+1,end);
        return root;
    }
}