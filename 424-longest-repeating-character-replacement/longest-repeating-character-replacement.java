class Solution {
    public int characterReplacement(String s, int k) {
        int l=0,ml=0,mf=0;
        int freq[]=new int[26];
        for(int r=0;r<s.length();r++){
            int index=s.charAt(r)-'A';
            freq[index]++;
            mf=Math.max(mf,freq[index]);
            while((r-l+1)-mf>k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            ml=Math.max(ml,r-l+1);
        }
        return ml;
    }
}