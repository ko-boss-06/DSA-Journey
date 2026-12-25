class Solution {
    public int compress(char[] chars) {
        
        int n = chars.length;
        int k = 0;
        int i = 0;

        while(i < n) {
            char c = chars[i];
            int count = 0;

            while(i < n && c == chars[i]){
                count++;
                i++;
            }

            chars[k++] = c;
            if(count > 1){
                for(char digit : String.valueOf(count).toCharArray()){
                    chars[k++] = digit;
                }
            }
            
        }
        return k;
    }
}