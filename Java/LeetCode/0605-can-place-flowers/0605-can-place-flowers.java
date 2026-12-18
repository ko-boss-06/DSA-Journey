class Solution {
    public boolean canPlaceFlowers(int[] fl, int n) {
        int len = fl.length;
        int count = 0;

        for(int i = 0; i < len; i++){

            if(fl[i] == 0){
                boolean left = i == 0 || fl[i - 1] == 0;
                boolean right = i == len - 1 || fl[i + 1] == 0;

                if(left && right){
                    fl[i] = 1;
                    count++;
                }
            }
        }

        return count >= n;
    }
}