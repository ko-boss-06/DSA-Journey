class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();

        for(int i = 1; i < n; i += 2){
            ans.append(s.charAt(i - 1));
            char c = (char) (s.charAt(i - 1) + (s.charAt(i) - '0'));
            ans.append(c);
        }
        if(n % 2 != 0){
            ans.append(s.charAt(n - 1));
        }
        return ans.toString();
    }
}