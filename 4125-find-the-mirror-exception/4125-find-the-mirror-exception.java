class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        boolean[] freq = new boolean[101];

        for(int i=0;i<n;i++) {
            freq[nums[i]] = true;
        }

        for(int i=0;i<n;i++) {
            int num = 0;
            int t = nums[i];
            while(t>0) {
                int r = t%10;
                num = (num*10) + r;
                t /= 10;
            }
            if(!freq[num]) {
                return nums[i];
            }
        }
        return -1;
    }
}