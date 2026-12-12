class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i]=-nums[i];
            }
        }
      int first=Integer.MIN_VALUE;
      int second=Integer.MIN_VALUE;
      for(int i=0;i<n;i++){
        if(nums[i]>first){
            second=first;
            first=nums[i];
        }
        else if(nums[i]>second){
            second=nums[i];
        }
      }
      return (long) first*second*100000L;
    }
}