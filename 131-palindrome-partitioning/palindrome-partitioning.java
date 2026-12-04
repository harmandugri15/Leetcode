class Solution {
    public boolean ispallindrome(String str,int start,int end){
        while(start<end){
            if(str.charAt(start++)!=str.charAt(end--)){
                return false;
            }
        }
        return true;
    }
    public List<List<String>> partition(String s) {
        List<List<String>> result=new ArrayList<>();
        List<String> curr=new ArrayList<>();
        backtrack(s,result,curr,0);
        return result;
    }
    public void backtrack(String s,List<List<String>> result,List<String> curr,int start){
        if(start==s.length()){
            result.add(new ArrayList(curr));
            return;
        }
        for(int end=start;end<s.length();end++){
            if(ispallindrome(s,start,end)){
                curr.add(s.substring(start,end+1));
                backtrack(s,result,curr,end+1);
                curr.remove(curr.size()-1);
            }
        }
    }
}