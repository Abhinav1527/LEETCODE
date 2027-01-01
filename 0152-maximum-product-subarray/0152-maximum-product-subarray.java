class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int maxP = nums[0];
        int minP = nums[0];
        int ans = nums[0];

        for(int i=1;i<n;i++) {
            if(nums[i] < 0) {
                int t = maxP;
                maxP = minP;
                minP = t;
            }

            maxP = Math.max(nums[i],maxP*nums[i]);
            minP = Math.min(nums[i],minP*nums[i]);
            ans = Math.max(ans,maxP);
        }
        return ans;
    }
}