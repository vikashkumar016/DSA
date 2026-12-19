class Solution {
    public int countPrefixes(String[] words, String s) {
        int count = 0;
        int n = s.length();

        for (String str : words) {
            int m = str.length();

            // A prefix cannot be longer than the target string s
            if (m > n) {
                continue;
            }

            boolean isPrefix = true;

            for (int i = 0; i < m; i++) {
                if (str.charAt(i) != s.charAt(i)) {
                    isPrefix = false;
                    break; 
                }
            }

            if (isPrefix) {
                count++;
            }
        }

        return count;
    }
}
