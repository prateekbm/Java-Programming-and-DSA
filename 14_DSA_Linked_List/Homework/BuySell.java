

public class BuySell
{
    public int maxProfit(int[] prices)
    {
        if(prices == null || prices.length < 2)
        {
            return 0;
        }

        int maxProfit = 0;

        for(int i = 0; i < prices.length - 1; i++)
        {
            for(int j = i + 1; j < prices.length; j++)
            {
                int profit = prices[j] - prices[i];




                if(profit > maxProfit)
                {
                    maxProfit = profit;
                    System.out.println("Buy price : " + i + " Selling price : " + j +  " and profot is : " + maxProfit);
                }

                
            }
        }
        

        return maxProfit;
    }


    
    public int maxProfitOptimized(int[] prices)
    {
        if(prices == null || prices.length < 2)
        {
            return 0;
        }
    
        int maxProfit = 0;
        int minValue = prices[0];
    
        
    
        for(int i = 1; i < prices.length; i++)
        {
            int profit = prices[i] - minValue;
    
            
    
            if(prices[i] < minValue)
            {
                minValue = prices[i];
                
                continue;
            }
            if(profit > maxProfit)
            {
                maxProfit = profit;
                System.out.println("Buy price : " + minValue + " Selling price : " + i +  " and profot is : " + maxProfit);
                
            }
        }
    
        return maxProfit;
    }


    public static void main(String[] args)
    {
        int[] prices = {7, 1, 5, 2, 3, 6, 9};

        BuySell obj = new BuySell();

        System.out.println(obj.maxProfit(prices));
        System.out.println();

        System.out.println(obj.maxProfitOptimized(prices));
    }
}
