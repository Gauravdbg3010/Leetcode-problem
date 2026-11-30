class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
       int total =0;
       int tunk =0;
       int start =0;

       for(int i=0;i<gas.length ;i++){
        int balance = gas[i]-cost[i];

         total += balance ;
         tunk  +=balance;

         if(tunk<0){
           start =i+1;
           tunk =0;
         }
        
         
       }

        if(total<0){
            return -1;
        }
       return start;
    }
}