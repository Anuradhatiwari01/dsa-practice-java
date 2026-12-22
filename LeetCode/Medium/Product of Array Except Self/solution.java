class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        int[] suf = new int[n];

        for(int i = 0; i < n; i++){
            pref[i] = 1;
            suf[i] = 1;
        }
        for(int i = 1; i < n; i++){
            pref[i] = nums[i-1]*pref[i-1];
        }
        for(int i = n-2; i >= 0; i--){
            suf[i] = nums[i+1]*suf[i+1]; 
        }
        int[] res = new int[n];
        for(int i = 0; i < n; i++){
            res[i] = pref[i]*suf[i];
        }
        return res;
    }
}