class Solution {
    public int minMoves(int[] nums) {
        int min = nums[0];
        int ans = 0;

        for(int n : nums){
            if(min > n)
                min = n;
            
            ans += n;
        }
        return ans - (min * nums.length);
    }
}