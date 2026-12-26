class Solution {
    private boolean check(char c){
        String vowels = "aeiouAEIOU";
        if(vowels.indexOf(c) == -1){
            return false;
        }
        return true;
    }
    public String reverseVowels(String s) {

        char[] chars = s.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while(left < right){

            while(left < right && !check(chars[left])){
                left++;
            }
            while(left < right && !check(chars[right])){
                right--;
            }

            if(left < right){
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
            }
            left++;
            right--;
        }
        return new String(chars);        
    }
}