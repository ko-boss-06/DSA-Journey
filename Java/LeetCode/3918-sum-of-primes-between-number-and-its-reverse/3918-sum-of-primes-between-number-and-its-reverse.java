class Solution {
    public int sumOfPrimesInRange(int n) {
        // if(n < 10) return 0;

        int r = reverse(n);
        int min = n >= r ? r : n;
        int max = n >= r ? n : r;

        return prime(min, max);
    }

    private int reverse(int n){
        int rev = 0;
        while(n > 0){
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return rev;
    }

    private int prime(int min, int max){
        
        int temp = min;
        if(temp == 1){
            temp = 2;
        }
        int sum = 0;
        while(temp <= max){
            int flag = 1; 
            for(int i = 2; i <= temp / i; i++){
                if(temp % i == 0){
                    flag = 0;
                    break;
                }
            }
            if(flag == 1){
                sum += temp;
            }
            temp++;
        }

        return sum;
    }
}