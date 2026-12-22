class Solution {
    public int rob(int[] nums) {
        int prev = 0;
        int prev2 = 0;

        for(int x : nums) {
            int curr = Math.max(x + prev2, prev);

            prev2 = prev;
            prev = curr;
        }

        return prev;
    }
}