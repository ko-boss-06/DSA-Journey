class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int n = nums.length;

        int[] pre = new int[n];
        int left = 1;
        for(int i = 0; i < n; i++){
            pre[i] = left;
            left *= nums[i];
        }

        int[] suf = new int[n];
        int right = 1;
        for(int i = n - 1; i >= 0; i--){
            suf[i] = right * pre[i];
            right *= nums[i];
        }

        return suf;
    }
}