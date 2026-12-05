class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int best = Integer.MAX_VALUE;
        int sum = 0,j = 0;
        int n = nums.length;

        for(int i = 0; i < n; i++){
            
            sum += nums[i];

            while(sum >= target){
                best = Math.min(best, i - j + 1);

                sum -= nums[j];
                j++;
            }
        }

        return best == Integer.MAX_VALUE ? 0 : best;
    }
}