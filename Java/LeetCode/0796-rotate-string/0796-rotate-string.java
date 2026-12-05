class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length() != goal.length()) return false;

        String answer = s.repeat(2);

        return answer.contains(goal);
    }
}