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
    public boolean isEvenOddTree(TreeNode root) {
        if(root == null){
            return true;
        }
        Queue<TreeNode > q = new LinkedList<>();
         q.offer(root);
         int level =0;

         while(!q.isEmpty()){
           
            int n = q.size();
            int preEven = Integer.MIN_VALUE;
            int preOdd = Integer.MAX_VALUE;

            for(int i= 0;i<n ;i++){
                 TreeNode curr = q.poll();

            if(curr.left != null) q.offer(curr.left);
            if(curr.right != null) q.offer(curr.right);

            if(level %2 == 0){
                if(curr.val % 2 ==0 || preEven >= curr.val) return false ;

                preEven = curr.val;

            }else{
                if(curr.val % 2== 1 || preOdd <= curr.val) return false;
                preOdd = curr.val;
            }
            }
            
            level +=1;
         }
         

         return true;

        
    }
}