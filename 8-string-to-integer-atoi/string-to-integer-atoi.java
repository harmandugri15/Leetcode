class Solution {
    public int myAtoi(String s) {
        s = s.trim();
        if (s.length() == 0) {
            return 0;
        }

        int sign = 1;
        int i = 0;

        // 1. Check sign (handles both '-' and '+')
        if (s.charAt(0) == '-') {
            sign = -1;
            i++;
        } else if (s.charAt(0) == '+') {
            i++;
        }

        // 2. Collect all consecutive digits into StringBuilder
        StringBuilder sb = new StringBuilder();
        while (i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            sb.append(s.charAt(i));
            i++;
        }

        // If no digits were found (e.g., "-", "+abc", "words")
        if (sb.length() == 0) {
            return 0;
        }

        // 3. Convert StringBuilder digits to integer and check overflow
        long result = 0;
        for (int j = 0; j < sb.length(); j++) {
            int digit = sb.charAt(j) - '0';
            result = result * 10 + digit;

            if (sign == 1 && result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            if (sign == -1 && (-result) < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
        }

        return (int) (sign * result);
    }
}
