class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;
        long minavg = Long.MAX_VALUE;
        long curr =0;
        long total =0;
        int ans =0;

        for(int num :nums){
            total +=num ;
        }

        for(int i =0;i<n;i++){
          curr +=nums[i];
          long diff = Math.abs(curr/(i+1)-(total-curr)/Math.max(n-i-1,1));

          if(diff<minavg){
            minavg = diff;
            ans =i;
          }
        }

        return ans;
        
    }
}