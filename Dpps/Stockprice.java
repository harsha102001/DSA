public class Stockprice 
{
    //O(n)2
    public static int gethighestprofit(int[] price)
    {
        int maxprofit=0;

        for(int i=0;i<price.length;i++)
        {
            int buyingPrice=price[i];
            for(int j=i+1;j<price.length;j++)
            {
                int sellingPrice=price[j];
                int profit=sellingPrice-buyingPrice;
                if(profit>maxprofit)
                {
                    maxprofit=profit;
                    System.out.println("Buying price "+price[i]+" Selling price "+price[j]+" profit is "+maxprofit);
                }
            }
        }

        return maxprofit;
    }

    //O(n)
    public static int gethighestprofitoptimized(int[] price) 
    {

        int minPrice = price[0];
        int maxProfit = 0;


        if(price.length==1)
        {
            return maxProfit;
        }

        for (int buy = 1; buy < price.length; buy++) 
        {
            int buyPrice=price[buy];
            int profit = buyPrice - minPrice;

            if (profit > maxProfit) 
            {
                maxProfit = profit;
                System.out.println("Buying price "+price[buy]+" Selling price "+minPrice+" profit is "+maxProfit);
            }

            if (price[buy] < minPrice) {
                minPrice = price[buy];
            }
        }

        return maxProfit;
    }

    public static void main(String[] args)
    {
        //int[] dailystockprice={100,20,80,40,10,50};
        //int[] dailystockprice={10,20,30,40,50};
        //int[] dailystockprice={50,40,30,20,10};
        int[] dailystockprice={10,11,7,13,15,6,8,5,14,19};

        
        //int result=gethighestprofit(dailystockprice);
        //System.out.println("max profit is "+result);

        //System.out.println();

        int result=gethighestprofitoptimized(dailystockprice);
        System.out.println("max profit is "+result);


        //int[] result=gethighestprofitoptimized(dailystockprice);

        //System.out.println("you will get maximum profit of $"+result[0]+" if you buy at $"+result[1]+" and sell at $"+result[2]);
    }
    
}
