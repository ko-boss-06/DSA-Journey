class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] answer = new int[nums.length];
        int i = 0, j = 1;

        for(int k = 0; k < nums.length; k++){
            if(nums[k] < 0){
                answer[j] = nums[k];
                j = j + 2;
            }
            else{
                answer[i] = nums[k];
                i = i + 2;
            }
        }

        return answer;
    }
}