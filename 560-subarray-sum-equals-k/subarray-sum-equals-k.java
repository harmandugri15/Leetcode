class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> hmap=new HashMap<>();
        int currsum=0;
        int count=0;
        hmap.put(0,1);
        for(int i=0;i<nums.length;i++){
            currsum+=nums[i];
            if(hmap.containsKey(currsum-k)){
                count+=hmap.get(currsum-k);
            }
            hmap.put(currsum,hmap.getOrDefault(currsum,0)+1);
        }
        return count;
    }
}