class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        // if(n<2){
        //     return s;
        // }
        StringBuilder sb = new StringBuilder();
     for(int i=0;i<n;i++){
        char ch=s.charAt(i);
        if(Character.isLetter(ch)){
            sb.append(ch);
        }
        else {
       char lastChar=sb.charAt(sb.length()-1);
       int num=s.charAt(i)-'0';
       char str= (char) (lastChar + num);
       sb.append(str);
        }
     }   
     return sb.toString();
    }
}