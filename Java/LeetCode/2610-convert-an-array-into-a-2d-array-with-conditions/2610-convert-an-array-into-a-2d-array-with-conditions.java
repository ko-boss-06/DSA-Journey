class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        
        int n = nums.length;

        int[] freq = new int[n + 1];
        int max = Integer.MIN_VALUE;
        for(int num : nums){
            if(++freq[num] > max){
                max = freq[num];
            }
        }

        List<List<Integer>> list = new ArrayList<>();

        for(int m = 0; m < max; m++){
            List<Integer> row = new ArrayList<>();

            for(int i = 1; i <= n; i++){
                if(freq[i] > 0){
                    row.add(i);
                    freq[i]--;
                }
            }
            list.add(row);

        }
        return list;
    }
}