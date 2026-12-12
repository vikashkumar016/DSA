class Solution {
    public int minOperations(int[] nums) {
        int n=nums.length;
        if(n<2){
            return 0;
        }
        int count=0;
        for(int i=1;i<n-1;i++){
           if(nums[i]>nums[i-1]){
            continue;
           }
           else if(nums[i]<=nums[i-1]) {
            int temp=nums[i-1]+1;
            int diff=temp-nums[i];
            count+=diff;
            nums[i]=temp;
           }
        } 
        if(nums[n-1]<=nums[n-2]){
         int temp=nums[n-2]+1;
            int diff=temp-nums[n-1];
            count+=diff;
            nums[n-1]=temp;   
        }
        for (int num : nums) {
    System.out.print(num + " "); // Output: 1 2 3 4 
}

        return count;
    }
}