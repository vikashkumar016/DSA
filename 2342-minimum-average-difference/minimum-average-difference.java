class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix= new long[n];
        prefix[0]=nums[0];
       for(int i=1;i<n;i++){
        prefix[i]=nums[i]+prefix[i-1];
       }
       int idx=-1;
         int val=Integer.MAX_VALUE;
       for(int i=0;i<n;i++){
       long leftAvg = prefix[i] / (i + 1);
      long rightAvg = (i == n - 1) ? 0 : (prefix[n - 1] - prefix[i]) / (n - i - 1);
      int avg = (int) Math.abs(leftAvg - rightAvg);
        if(avg<val){
            val=avg;
            idx=i;
        }
       }   
        return idx; 
    }
}