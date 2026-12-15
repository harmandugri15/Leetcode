class Solution {
    public int maxProfit(int[] prices) {
        int maxp=0;
        int curr=prices[0];

        for(int right=1;right<prices.length;right++){
            int currp=prices[right]-curr;
            maxp=Math.max(currp,maxp);
            curr=Math.min(curr,prices[right]);
        }
        return maxp;
    }
}