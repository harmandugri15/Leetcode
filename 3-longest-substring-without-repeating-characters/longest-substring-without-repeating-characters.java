class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] st=s.toCharArray();
        int left=0;
        int len=0;
        HashSet<Character> hs=new HashSet<>();
        for(int i=0;i<st.length;i++){
            char ch=st[i];
            while(hs.contains(ch)){
                hs.remove(st[left++]);
            }
            hs.add(ch);
            len=Math.max(len,i-left+1);
        }
        return len;
    }
}