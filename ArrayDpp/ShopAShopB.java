/*Given prices of the same items at Shop A and Shop B, return how much money is saved by
buying each item at the cheaper shop instead of buying everything at Shop A.
Input to the function:  [100, 250, 80, 40] and [90, 260, 70, 45]
Return from the function:  20*/

package ArrayDpp;

public class ShopAShopB 
{
    public static int getcheaper(int[] price1 ,int[] price2)
    {
        if(price1==null || price1.length==0 || price2==null ||price2.length==0)
        {
            return -1;
        }

        if(price1.length!=price2.length)
        {
            return -1;
        }


        int sum=0;
        for(int i=0;i<price1.length;i++)
        {
            if(price1[i]> price2[i])
            {
                sum=sum+(price1[i]-price2[i]);
            }
        }
        return sum;
    }

    public static void main(String[] args)
    {
        int [] a={100, 250, 80, 40};
        int [] b={90, 260, 70, 45};
        int result=getcheaper(a, b);
        System.out.println(result);
    }
    
}
