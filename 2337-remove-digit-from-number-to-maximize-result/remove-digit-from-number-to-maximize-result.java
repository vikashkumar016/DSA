class Solution {
    public String removeDigit(String s, char digit) {
      String maxStr = ""; // Tracks the largest string found so far
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == digit) {
                String temp = s.substring(0, i) + s.substring(i + 1);
                
                // Compare strings directly instead of Integer.parseInt()
                if (temp.compareTo(maxStr) > 0) {
                    maxStr = temp;
                }
            }
        }
        
        return maxStr;
    }
}