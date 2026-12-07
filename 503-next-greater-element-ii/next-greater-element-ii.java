class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n =nums.length;

        int []ans = new int [nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=-1;
            for(int j= 1;j<nums.length;j++){
                int idx = (i+j)%n;

                if(nums[idx]>nums[i]){
                    ans[i] = nums[idx];
                    break;
                }
            }

        }
        return ans;

        
    }
}