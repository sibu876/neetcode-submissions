class Solution {
    public int maxProfit(int[] prices) {
        int diff = 0;
        int min = Integer.MAX_VALUE;
        for(int price: prices){
            if(price <= min){
                min = price;
            }
            diff = Math.max(diff, price - min);
        }

        return diff;
    }
}
