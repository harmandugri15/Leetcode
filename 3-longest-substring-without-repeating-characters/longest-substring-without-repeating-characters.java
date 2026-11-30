class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0;
        char[] st=s.toCharArray();
        int n=st.length;
        int maxlen=0;
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<n;i++){
            char right=st[i];
            while(set.contains(right)){
                set.remove(st[left]);
                left++;
            }
            set.add(right);
            maxlen=Math.max(maxlen,i-left+1);
        }
        return maxlen;
    }
}