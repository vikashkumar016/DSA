class Solution {
    public int minIncrementForUnique(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int count=0;
        for(int i=1;i<n;i++){
            if(nums[i]<=nums[i-1]){
             int temp=nums[i-1]+1;
             count+=temp-nums[i];
             nums[i]=temp;
            }
            else {
                continue;
            }
        }
        for(int i:nums){
            System.out.print(i+" ");
        }
        return count;
    }
}