class Solution {
    public int maxProfit(int[] p) {
        int ans = 0;
        int min = p[0];

        for(int a : p){
            if(a < min)
                min = a;
            ans = Math.max(ans, a - min);
        }
        return ans;
    }
}