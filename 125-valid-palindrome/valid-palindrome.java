class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll("[^0-9a-z]","");
        StringBuilder a=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            a.append(s.charAt(i));
        }
        return (a.toString().equals(s));
    }
}