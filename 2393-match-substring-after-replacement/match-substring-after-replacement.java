
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        int n = s.length();
        int m = sub.length();

        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (int i = 0; i < mappings.length; i++) {
    char oldChar = mappings[i][0];
    char newChar = mappings[i][1];

    if (!map.containsKey(oldChar)) {
        map.put(oldChar, new HashSet<>());
    }

    map.get(oldChar).add(newChar);
}

        for (int i = 0; i <= n - m; i++) {

            boolean valid = true;

            for (int j = 0; j < m; j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b) {

                    if (!map.containsKey(a) ||
                        !map.get(a).contains(b)) {

                        valid = false;
                        break;
                    }
                }
            }

            if (valid) {
                return true;
            }
        }

        return false;
    }
}
