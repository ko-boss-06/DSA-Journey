class Solution {
    public int minAddToMakeValid(String s) {
        int n = s.length();
        int req = 0;
        char[] stack = new char[n];
        int head = 0;

        for(char c : s.toCharArray()){
            if(c == '(') stack[head++] = ')';
            else{
                if(head == 0) req++;
                else if(c == stack[head - 1]) head--;
            }
        }
        return req + head;
    }
}