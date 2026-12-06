class Solution {

    public int mirrorDistance(int n) {
        int temp = n;
        int rev = 0;

        while(temp != 0){
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        int ans = n - rev;
        if(ans > 0){
            return ans;
        }
        return ans * -1;
    }
}