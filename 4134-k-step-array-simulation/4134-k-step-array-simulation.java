class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;
        int[] upd = nums.clone();

        while(k-->0) {
            for(int i=0;i<n;i++) {
                if(i>0 && nums[i] > nums[i-1]) {
                    upd[i] = upd[i] + 1;
                }

                if(i<n-1 && nums[i] <= nums[i+1]) {
                    upd[i] = upd[i] - 1;
                }
            }
            nums = upd.clone();
        }

        return nums;
    }
}