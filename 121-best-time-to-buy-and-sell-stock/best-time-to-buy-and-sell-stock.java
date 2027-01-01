class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int buy=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(prices[i]<buy){
                buy=prices[i];
            }
            int profit=prices[i]-buy;
            max=Math.max(profit,max);
        }
        return max;
    }
}