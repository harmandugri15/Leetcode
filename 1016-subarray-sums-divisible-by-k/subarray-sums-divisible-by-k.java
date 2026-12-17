class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int prefixsum=0;
        int count=0;
        HashMap<Integer,Integer> hmap=new HashMap<>();
        hmap.put(0,1);
        for(int i=0;i<nums.length;i++){
            prefixsum+=nums[i];
            int divisor=((prefixsum%k)+k)%k;
            if(hmap.containsKey(divisor)){
                count+=hmap.get(divisor);
            }
            hmap.put(divisor,hmap.getOrDefault(divisor,0)+1);
        }
        return count;
    }
}