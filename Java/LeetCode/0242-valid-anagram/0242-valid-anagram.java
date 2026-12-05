class Solution {
    public boolean isAnagram(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(n != m) return false;
        int[] visit = new int[26];

        for(int i = 0; i < n; i++){
            visit[s.charAt(i) - 'a']++;
            visit[t.charAt(i) - 'a']--;
        }
        for(int j = 0; j < 26; j++){
            if(visit[j] != 0) return false;
        }
        return true;
    }
}