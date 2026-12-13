class Solution {
    public String reverseVowels(String s) {
        char[] arr= s.toCharArray();
        int i=0;
        int j=arr.length-1;
       while(i<j){
        if("aeiouAEIOU".indexOf(arr[i]) != -1 && "aeiouAEIOU".indexOf(arr[j]) != -1){
            char temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        else if("aeiouAEIOU".indexOf(arr[i]) != -1){
            j--;
        }
        else {
            i++;
        }
       }
       return new String(arr);
    }
}