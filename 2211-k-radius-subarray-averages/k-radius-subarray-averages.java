class Solution {
    public int[] getAverages(int[] nums, int k) {
        if(k==0){
            return nums;
        }
        int n=nums.length;
        long[] prefix= new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=nums[i]+prefix[i-1];
        }
        int[] res= new int[n];
        int div=2*k+1;
        for(int i=0;i<n;i++){
            int temp=i-k;
            int temp2=i+k;
            if (temp >= 0 && temp2 < n) {
    long sum = prefix[temp2];

    if (temp > 0) {
        sum -= prefix[temp - 1];
    }

    res[i] = (int)(sum / div);
}
            else {
                res[i]=-1;
            }
        }
        return res;
    }
}