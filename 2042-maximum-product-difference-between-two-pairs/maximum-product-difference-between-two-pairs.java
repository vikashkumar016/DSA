class Solution {
    public int maxProductDifference(int[] nums) {
        int a=Integer.MIN_VALUE;
        int b=Integer.MIN_VALUE;
        int c=Integer.MAX_VALUE;
        int d=Integer.MAX_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]>a){
                b=a;
                a=nums[i];
            }
            else if(nums[i]>b){
                b=nums[i];
            }
        }
        for(int i=0;i<n;i++){
            if(nums[i]<c){
                d=c;
                c=nums[i];
            }
            else if(nums[i]<d){
                d=nums[i];
            }
        }
        return (a*b)-(c*d);
    }
}