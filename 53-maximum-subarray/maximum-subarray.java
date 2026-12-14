class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int max = Integer.MIN_VALUE;
        for(int x : nums){
            sum=Math.max(x,sum+x);
            max=Math.max(sum,max);
        }
        return max;
    }
}