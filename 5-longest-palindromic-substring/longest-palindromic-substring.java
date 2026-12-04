class Solution {
    public boolean ispall(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start++) != s.charAt(end--)) {
                return false;
            }
        }
        return true;
    }

    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";
        
        int maxLen = 0;
        int bestStart = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length(); j++) {
                // Only check ispall if this substring is longer than our current best
                if (j - i + 1 > maxLen && ispall(s, i, j)) {
                    maxLen = j - i + 1;
                    bestStart = i;
                }
            }
        }
        
        return s.substring(bestStart, bestStart + maxLen);
    }
}
