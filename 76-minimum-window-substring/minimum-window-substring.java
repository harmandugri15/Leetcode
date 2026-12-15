class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length() || t.length() == 0) {
            return "";
        }

        // 1. Count characters needed from 't' (not 's')
        HashMap<Character, Integer> hmap = new HashMap<>();
        for (char i : t.toCharArray()) {
            hmap.put(i, hmap.getOrDefault(i, 0) + 1);
        }

        // 2. Both pointers start at 0
        int left = 0;
        int right = 0;
        int count = hmap.size(); // Number of unique chars left to match
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {
            char rChar = s.charAt(right);
            if (hmap.containsKey(rChar)) {
                hmap.put(rChar, hmap.get(rChar) - 1);
                if (hmap.get(rChar) == 0) {
                    count--;
                }
            }
            right++;

            // 3. Shrink from 'left' while the window is valid
            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }

                char lChar = s.charAt(left);
                if (hmap.containsKey(lChar)) {
                    hmap.put(lChar, hmap.get(lChar) + 1);
                    if (hmap.get(lChar) > 0) {
                        count++;
                    }
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
