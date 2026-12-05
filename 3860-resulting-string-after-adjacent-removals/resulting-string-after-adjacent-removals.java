class Solution {
    public String resultingString(String s) {
        Stack<Character>stack= new Stack<>();
        StringBuilder sb= new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char curr=s.charAt(i);

            if (!stack.isEmpty()) {

                char prev = stack.peek();

                if ((prev - 'a' + 1) % 26 == (curr - 'a') % 26 ||
                    (curr - 'a' + 1) % 26 == (prev - 'a') % 26) {

                    stack.pop();
                    continue;
                }
            }
            stack.push(curr);
        }
        for(char ch:stack){
            sb.append(ch);
        }
        return sb.toString();
    }
}