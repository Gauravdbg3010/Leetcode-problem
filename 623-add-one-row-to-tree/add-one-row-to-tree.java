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
    public TreeNode addOneRow(TreeNode root, int val, int depth) {


        if(depth == 1){
            TreeNode  newRoot = new TreeNode(val);
            newRoot.left = root;

            return newRoot ;
        }

        Queue<TreeNode> q = new LinkedList<>();

        q.offer(root);
        int level = 1;

        while(!q.isEmpty()){
            int size = q.size();

            if(level == depth -1){
                for(int i =0;i<size ;i++){
                     TreeNode curr = q.poll();
                    TreeNode newleft = new TreeNode(val) ;

                    newleft.left = curr.left ;

                    TreeNode newRight = new TreeNode (val);
                    newRight.right = curr.right ;

                    curr.left = newleft;
                    curr.right= newRight;
                }
                return root;
            }

            for(int i=0;i<size ;i++){

                TreeNode curr =  q.poll();

                if(curr.left != null) q.offer(curr.left);

                if(curr.right != null) q.offer(curr.right);

            }

                level ++;

             }

        return root ;
        
    }
}