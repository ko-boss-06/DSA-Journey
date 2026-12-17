class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;

        int[] ans = new int[n];
        ans[n - 1] = -1;
        // int k = n - 1;
        for(int i = n - 1; i > 0; i--){
            if(arr[i] > ans[i]){
                ans[i - 1] = arr[i];
            }
            else{
                ans[i - 1] = ans[i];
            }
        }

        return ans;
    }
}