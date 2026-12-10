class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
   HashMap<Integer, Integer> map = new HashMap<>();

for (int i = operations.length - 1; i >= 0; i--) {
    int val1 = operations[i][0];
    int val2 = operations[i][1];
    
    map.put(val1, map.getOrDefault(val2, val2));
}

for (int i = 0; i < n; i++) {
    if (map.containsKey(nums[i])) {
        nums[i] = map.get(nums[i]);
    }
}

        return nums;
    }
}