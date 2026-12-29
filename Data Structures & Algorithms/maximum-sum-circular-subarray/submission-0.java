class Solution {

    int kadensMax(int[] nums, int n) {
        int currSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < n; i++) {
            currSum = Math.max(currSum + nums[i], nums[i]);
            maxSum = Math.max(maxSum, currSum);
        }

        return maxSum;
    }

    int kadensMin(int[] nums, int n) {
        int currSum = nums[0];
        int mixSum = nums[0];

        for (int i = 1; i < n; i++) {
            currSum = Math.min(currSum + nums[i], nums[i]);
            mixSum = Math.min(mixSum, currSum);
        }

        return mixSum;
    }

    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;

        int SUM = 0;
        for (int i = 0; i < n; i++) {
            SUM += nums[i];
        }

        int minSum = kadensMin(nums, n);
        int maxSum = kadensMax(nums, n);

        int circularSum = SUM - minSum;

        if (maxSum > 0) {
            return Math.max(maxSum, circularSum);
        }

        return maxSum;
    }
}