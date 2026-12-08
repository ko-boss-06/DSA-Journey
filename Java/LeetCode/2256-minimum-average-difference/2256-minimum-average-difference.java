class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;

        long sum = 0;
        for(int num : nums){
            sum += num;
        }

        long leftSum = 0;
        long min = Integer.MAX_VALUE;
        int idx = -1;

        for(int i = 0; i < n; i++){
            
            leftSum += nums[i];

            long rightSum = sum - leftSum;

            long leftAvg = leftSum / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : rightSum / (n  - i - 1);

            long diff = Math.abs(rightAvg - leftAvg);

            if(diff < min){
                min = diff;
                idx = i;
            }


        }

        return idx;


    }
}