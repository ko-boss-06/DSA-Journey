class Solution {
    public int[] arrayChange(int[] nums, int[][] ops) {
        int n = nums.length;
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            map.put(nums[i], i);
        }

        for(int[] op : ops){
            int x = op[0],
                y = op[1];
            
            int idx = map.get(x);
            nums[idx] = y;
            map.remove(x);
            map.put(y, idx);
        }

        return nums;
    }
}