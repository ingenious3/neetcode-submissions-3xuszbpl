class Solution {
    public int firstMissingPositive(int[] nums) {
        // Arrays.sort(nums);
        // int missing = 1;
        // for (int n: nums) {
        //     if (n > 0 && n == missing) {
        //         missing++;
        //     }
        // }
        // return missing;
        int n = nums.length;
        int i = 0;
        while (i < n) {
            if (nums[i] <= 0 || nums[i] > n) {
                i++;
                continue;
            }
            int index = nums[i]-1;
            if (nums[index] != nums[i]) {
                int tmp = nums[i];
                nums[i] = nums[index];
                nums[index] = tmp;
            } else {
                i++;
            }
        }
        for (i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }
}