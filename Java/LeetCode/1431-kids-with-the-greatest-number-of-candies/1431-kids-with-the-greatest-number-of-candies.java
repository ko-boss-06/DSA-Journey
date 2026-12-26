class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int ex) {
        
        List<Boolean> ans = new ArrayList<>();
        int max = 0;
        for(int c : candies){
            if(c > max) max = c;
        }
        for(int c : candies){
            if(c + ex >= max){
                ans.add(true);
            }
            else{
                ans.add(false);
            }
        }

        return ans;
    }
}