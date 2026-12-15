class Solution {
    public String longestPalindrome(String s) {
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++){
            int l1=pallen(s,i,i);
            int l2=pallen(s,i,i+1);
            int maxlen=Math.max(l1,l2);
            if(end-start<maxlen){
                start=i-(maxlen-1)/2;
                end=i+maxlen/2;
            }
        }
        return s.substring(start,end+1);
    }
    public int pallen(String a,int left,int right){
        while(left>=0 && right<a.length() && a.charAt(left)==a.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
}