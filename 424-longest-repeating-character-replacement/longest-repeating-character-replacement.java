class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> hmap = new HashMap<>();
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);

            hmap.put(rightChar, hmap.getOrDefault(rightChar, 0) + 1);

            maxFreq = Math.max(maxFreq, hmap.get(rightChar));
            
            while ((right - left + 1) - maxFreq > k) {
                char leftChar = s.charAt(left);
                hmap.put(leftChar, hmap.get(leftChar) - 1);
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
