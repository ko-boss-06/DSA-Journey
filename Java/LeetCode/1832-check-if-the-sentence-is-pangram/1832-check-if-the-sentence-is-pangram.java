class Solution {
    public boolean checkIfPangram(String sentence) {
        
        int[] appears = new int[26];

        for(char c : sentence.toCharArray()){
            appears[c - 'a']++;
        }

        for(int appear : appears){
            if(appear == 0){
                return false;
            }
        }
        return true;
    }
}