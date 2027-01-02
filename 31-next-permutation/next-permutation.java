class Solution {
    public void nextPermutation(int[] nums) {


        int pivot = -1;
        int n = nums.length;

        // Step 1: Find pivot
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // Step 2: If pivot not found
        if (pivot == -1) {
            int li = 0;
            int hi = n - 1;

            while (li < hi) {
                int temp = nums[li];
                nums[li] = nums[hi];
                nums[hi] = temp;

                li++;
                hi--;
            }
            return;
        }

        // Step 3: Find smallest greater element
        int idx = -1;
        int min = Integer.MAX_VALUE;

        for (int i = pivot + 1; i < n; i++) {
            if (nums[i] > nums[pivot] ) {
                min = nums[i];
                idx = i;
            }
        }

        // Step 4: Swap
        int temp = nums[pivot];
        nums[pivot] = nums[idx];
        nums[idx] = temp;

        // Step 5: Reverse right side
        int j = pivot + 1;
        int right = n - 1;

        while (j < right) {
            int temp1 = nums[j];
            nums[j] = nums[right];
            nums[right] = temp1;

            j++;
            right--;
        }
    }
}

 