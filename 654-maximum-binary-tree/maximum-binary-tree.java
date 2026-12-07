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
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return construct(nums ,0,nums.length-1);
      
        
    }

    public TreeNode  construct (int []nums ,int start , int end){

        if(start >end){
            return null;
        }
        int idx =start ;

        for(int  i= start  ; i<=end ;i++){
            if(nums[i] >nums[idx]){
                idx = i;
            }

        }

        TreeNode curr = new TreeNode (nums[idx]);
          curr.left = construct(nums , start ,idx-1);
          curr.right = construct(nums,idx+1 ,end);

          return curr;
    }
}