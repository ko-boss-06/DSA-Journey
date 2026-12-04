class Solution {
    public int singleNumber(int[] nums) {
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        for(int m : map.keySet()){
            if(map.get(m) != 3)
                return m;
        }
        return 0;
    }
}