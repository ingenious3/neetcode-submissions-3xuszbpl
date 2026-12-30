class Solution {
    public int maxFrequency(int[] nums, int k) {
        Arrays.sort(nums);
        long total = 0;
        int l = 0;
        for (int r = 0; r < nums.length; r++) {
            total+=nums[r];
            if ((r-l+1)*1L*nums[r] > total+k) {
                total -= nums[l];
                l++;
            }
        }
        return nums.length-l;
    }
}