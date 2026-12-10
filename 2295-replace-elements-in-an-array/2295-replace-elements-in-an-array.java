class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++) {
            hm.put(nums[i],i);
        }

        int m = operations.length;
        for(int i=0;i<m;i++) {
            int oldEle = operations[i][0];
            int newEle = operations[i][1];

            int idx = hm.get(oldEle);
            nums[idx] = newEle;

            hm.remove(oldEle);
            hm.put(newEle,idx);
        }

        return nums;
    }
}