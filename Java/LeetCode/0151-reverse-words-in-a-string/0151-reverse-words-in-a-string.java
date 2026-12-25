class Solution {
    public String reverseWords(String s) {
        
        String[] rev = s.trim().split(" +");

        // for(String r : rev){
        //     System.out.print(r + " ");
        // }

        StringBuilder sb = new StringBuilder();
        int k = 0;

        for(int i = rev.length - 1; i >= 0; i--){
            sb.append(rev[i]);
            if(k++ < rev.length - 1){
                sb.append(" ");
            }
        }

        return sb.toString();
    }
}