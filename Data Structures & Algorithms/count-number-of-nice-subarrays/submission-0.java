class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int[] prefixCount = new int[nums.length + 1];
        prefixCount[0] = 1;
        int odd = 0, res = 0;

        for (int num : nums) {
            odd += num % 2;
            if (odd >= k) {
                res += prefixCount[odd - k];
            }
            prefixCount[odd]++;
        }

        return res;
    }
}
