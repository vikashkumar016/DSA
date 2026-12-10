
class Solution {
    public String minWindow(String s, String t) {

        int[] need = new int[128];
        int[] window = new int[128];

        // Count required characters
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0;
        int formed = 0;
        int required = t.length();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            // Add right character
            char c = s.charAt(right);
            window[c]++;

            if (need[c] > 0 && window[c] <= need[c]) {
                formed++;
            }

            // Shrink while window is valid
            while (formed == required) {

                int len = right - left + 1;

                // Update minimum answer
                if (len < minLength) {
                    minLength = len;
                    start = left;
                }

                // Remove left character
                char removed = s.charAt(left);
                window[removed]--;

                if (need[removed] > 0 &&
                    window[removed] < need[removed]) {
                    formed--;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}
