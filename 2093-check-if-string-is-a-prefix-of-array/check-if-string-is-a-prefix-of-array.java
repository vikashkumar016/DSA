class Solution {
    public boolean isPrefixString(String s, String[] words) {
        boolean isBol=false;
        String str="";
        for(String st:words){
            str+=st;
            if(str.equals(s)){
                isBol=true;
            }
        }
        return isBol;
    }
}