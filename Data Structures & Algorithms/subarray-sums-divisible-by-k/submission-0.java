class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int prefixSum = 0, res = 0;
        Map<Integer, Integer> prefixCnt = new HashMap<>();
        prefixCnt.put(0,1);
        for (int n: nums) {
            prefixSum += n;
            int remain = prefixSum % k;
            if (remain < 0) {
                remain += k;
            }
            res += prefixCnt.getOrDefault(remain, 0);
            prefixCnt.put(remain, prefixCnt.getOrDefault(remain, 0)+1);
        }
        return res;
    }
}