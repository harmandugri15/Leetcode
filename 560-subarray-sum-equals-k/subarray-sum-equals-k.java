class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0;
        int prefixsum=0;
        HashMap<Integer,Integer> hmap=new HashMap<>();
        hmap.put(0,1);
        for(int i:nums){
            prefixsum+=i;
            if(hmap.containsKey(prefixsum-k)){
                count+=hmap.get(prefixsum-k);
            }
            hmap.put(prefixsum,hmap.getOrDefault(prefixsum,0)+1);
        }
        return count;
    }
}