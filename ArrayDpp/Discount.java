/*Given prices of items in a shopping cart, give a 10% discount if the total is above 1000. Return
the amount to pay.
Input to the function:  [400, 350, 450]
Return from the function:  1080*/
package ArrayDpp;

public class Discount 
{
    public static double getdiscount(int[] price)
    {
        if(price==null || price.length==0)
        {
            return -1;
        }

        double sum=0;

        for(int i=0;i<price.length;i++)
        {
            sum=sum+price[i];
        }

        for(int i=0;i<price.length;i++)
        {
            if(price[i]<=0)
            {
                return -1;
            }
        }

        if(sum>1000)
        {
            sum=sum-(sum*0.1);
        }
        return sum;

    }

    public static void main(String[] args)
    {
        //int [] a={400,350,450};
        //int[] a={200,300,400};
        //int[] a={1000,500};
        //int[] a={-1000};
        int[] a={0,0,0};
        double result=getdiscount(a);
        System.out.println(result);

    }
    
}
