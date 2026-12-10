class Solution {
    public int longestOnes(int[] nums, int k) {
        int i = 0;
        int zeros = 0;
        int maxLen = 0;

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] == 0) {
                zeros++;
            }
            while (zeros > k) {
                if (nums[i] == 0) {
                    zeros--;
                }
                i++;
            }
            maxLen = Math.max(maxLen, j - i + 1);
        }
        return maxLen;
    }
}