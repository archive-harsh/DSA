class Solution {
    public int rob(int[] nums) {
        int prev=0,prev2=0;
        for(int x:nums){
            int curr = Math.max(prev2+x , prev);
            prev2=prev;
            prev=curr;
        }
        return prev;
    }
}