class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int result = 0;

        for(int i=0; i<prices.length-1; i++){
            for(int j=i+1; j<prices.length; j++){
                result = prices[j] - prices[i];
                if(result > profit) profit = result;
            }
        }
        return profit;









        // int min = prices[0];
        // int profit = 0;
        // int min_index = 0;

        // for(int i=1; i<prices.length; i++){
        //     if(prices[i] < min){
        //         min = prices[i];
        //         min_index = i;
        //     }
        // }

        // int max = prices[min_index];
        // for(int j=min_index; j<prices.length; j++){
        //     if(prices[j] > max){
        //         max = prices[j];
        //     }
        // }
        // if(max < min) profit = 0;
        // else profit = max - min;

        // System.out.println(min);
        // System.out.println(max);

        // return profit;

    }
}
