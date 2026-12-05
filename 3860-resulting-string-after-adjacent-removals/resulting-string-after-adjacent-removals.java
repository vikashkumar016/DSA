class Solution {
    public String resultingString(String s) {
      StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char curr = s.charAt(i);

            if (sb.length() > 0) {

                char prev = sb.charAt(sb.length() - 1);

                if ((prev - 'a' + 1) % 26 == (curr - 'a') % 26 ||
                    (curr - 'a' + 1) % 26 == (prev - 'a') % 26) {

                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }

            sb.append(curr);
        }

        return sb.toString();

    }
}