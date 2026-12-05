class Solution {
    public int minMoves(int[] nums) {
        int max = nums[0];
        int ans = 0;

        for(int n : nums){
            max = (n > max) ? n : max;
            ans += n;
        }
        return nums.length * max - ans;
    }
}