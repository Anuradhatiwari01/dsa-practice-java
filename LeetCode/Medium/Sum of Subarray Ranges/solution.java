class Solution {
    public long subArrayRanges(int[] nums) {
        long sumAns = 0;

        for(int i = 0; i < nums.length; i++){
            int mx = Integer.MIN_VALUE;
            int mn = Integer.MAX_VALUE;

            for(int j = i; j < nums.length; j++){
                mx = Math.max(nums[j], mx);
                mn = Math.min(nums[j], mn);

                sumAns += mx - mn;
            }
        }
        return sumAns;
    }
}