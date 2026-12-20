class Solution {
    public long extremumRatioSum(int[] nums) {
        long total = 0;
        long runLength = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                runLength++;
            } else {
                total += runLength * (runLength + 1) / 2;
                runLength = 1;
            }
        }

        total += runLength * (runLength + 1) / 2;
        return total;
    }
}