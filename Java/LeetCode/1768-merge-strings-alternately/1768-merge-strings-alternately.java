class Solution {
    public String mergeAlternately(String word1, String word2) {
        int a = word1.length();
        int b = word2.length();

        int n = (a < b) ? a : b;
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < n; i++){
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }

        if(a > b){
            sb.append(word1.substring(b, a));
        }
        else{
            sb.append(word2.substring(a, b));
        }

        return sb.toString();
    }
}