package warmup;/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.



Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.


Constraints:

1 <= prices.length <= 105
0 <= prices[i] <= 104
 */


public class BestTimeToBuyAndSellStocks {

    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;

        int lowestSoFar = Integer.MAX_VALUE;
        int profit = 0;
        int profitRightNow = 0;


        for (int i = 0; i < prices.length; i++) {
            if (lowestSoFar > prices[i]) {
                lowestSoFar = prices[i];
            }

            profitRightNow = prices[i] - lowestSoFar;

            if (profitRightNow > profit) {
                profit = profitRightNow;
            }

        }
        return profit;
    }


    static void main(String[] args) {
        /*int[] stockPrices = new int[]{7, 6, 4, 3, 1};
        IO.println(maxProfit(stockPrices));*/

        int[] stockPrices = new int[]{7, 1, 5, 3, 6, 4};
        IO.println(maxProfit(stockPrices));

        stockPrices = null;
        IO.println(maxProfit(stockPrices));

        stockPrices = new int[]{2, 4, 1};
        IO.println(maxProfit(stockPrices));
    }
}

