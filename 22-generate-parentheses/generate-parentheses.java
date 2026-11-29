class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>ans = new ArrayList<>();
        StringBuilder current  = new StringBuilder();
        backtrack(0,0,n,ans,current);
        return ans;
        
    }

    public void backtrack(int open , int close , int n , List<String>ans,StringBuilder current ){
        if(current.length() == 2*n){
            ans.add(current.toString());
            return;
        }
        if(open <n){
            current.append('(');
            backtrack(open+1,close,n,ans,current);
            current.deleteCharAt(current.length()-1);
        }
        if(close<open){
            current.append(')');
            backtrack(open,close+1,n,ans,current);
            current.deleteCharAt(current.length()-1);
        }
    }
}