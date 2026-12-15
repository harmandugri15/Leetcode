class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        if(strs.length==0 || strs==null){
            return ans;
        }
        HashMap<String,List<String>> hmap=new HashMap<>();
        int n=strs.length;
        for(String a:strs){
            char[] k=a.toCharArray();
            Arrays.sort(k);
            String newstr=new String(k);
            hmap.putIfAbsent(newstr,new ArrayList<>());
            hmap.get(newstr).add(a);
        }
        for(List<String> aa : hmap.values()){
            ans.add(aa);
        }
        return ans;
    }
}