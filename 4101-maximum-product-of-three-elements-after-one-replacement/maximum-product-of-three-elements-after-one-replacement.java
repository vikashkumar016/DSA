class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        
        long twoLargestPos = (long) nums[n - 1] * nums[n - 2];
        long twoSmallestNeg = (long) nums[0] * nums[1];
        
        // Also check one from each end in case there is only 1 large positive and 1 large negative
        long mixed = Math.abs((long) nums[0] * nums[n - 1]);
        
        long bestPair = Math.max(mixed, Math.max(twoLargestPos, twoSmallestNeg));
        return bestPair * 100000L;
    }
}