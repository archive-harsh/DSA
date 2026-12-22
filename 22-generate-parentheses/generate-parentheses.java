class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result= new ArrayList<>();
        solve(n,0,0,"",result);
        return result;
    }
    public void solve(int n, int open, int close,String s, List<String> result){
        if(s.length()==2*n){
            result.add(s);
            return;
        }
        if(open<n) solve(n,open+1,close,s+'(',result);
        if(close<open)solve(n,open,close+1,s+')',result);
    }
}