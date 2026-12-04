class Solution {
    public String convert(String s, int numRows) {
        int n = s.length();

        if(numRows == 1 || numRows >= n){
            return s;
        }

        StringBuilder[] row = new StringBuilder[numRows];
        for(int i = 0; i < numRows; i++){
            row[i] = new StringBuilder();
        }

        int pointer = 0,dir = 1;

        for(char c : s.toCharArray()){
            row[pointer].append(c);

            if(pointer == 0){
                dir = 1;
            }
            else if(pointer == numRows - 1){
                dir = -1;
            }
            pointer += dir;
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < numRows; i++){
            ans.append(row[i]);
        }

        return ans.toString();
    }
}