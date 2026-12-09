class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result=new ArrayList<>();
        HashMap<String,List<String>> hmap=new HashMap<>();
        for(String d:strs){
            char[] y=d.toCharArray();
            Arrays.sort(y);
            String newStr=new String(y);

            hmap.putIfAbsent(newStr,new ArrayList<>());
            hmap.get(newStr).add(d);
        }
        return new ArrayList<>(hmap.values());
    }
}