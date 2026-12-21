class Solution {
    public int[] plusOne(int[] digits) {
        
        // StringBuilder sb = new StringBuilder();

        if(digits[digits.length - 1] < 9){
            digits[digits.length - 1]++;
            return digits;
        }

        boolean toChange = true;

        for(int d : digits){
            if(d != 9){
                toChange = false;
                break;
            }
        }
        
        if(toChange){
            int[] ans = new int[digits.length + 1];
            ans[0] = 1;
            return ans;
        }

        int carry = 1;
        for(int i = digits.length - 1; i >= 0; i--){
            int curr = digits[i] + carry;

            digits[i] = curr % 10;
            carry = curr / 10;
        }

        return digits;

    }
}