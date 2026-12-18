/* Return how many numbers are divisible by both 3 and 5.
Input to the function:  [15, 9, 30, 10, 45, 7]
Return from the function:  3    */

package ArrayDpp;

public class Divby3and5 
{
    public static int getdivbythreeangfive(int[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        int count=0;
        for(int i=0;i<num.length;i++)
        {
            if(num[i]%3==0 && num[i]%5==0)
            {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,30};
        //int[] a={0,0,0,0,0,0};
        //int[] a={-10,-11,-4,-20,-1};
        //int[] a={-11,0,37,15};
        //int[] a={40, 22, 35, 90, 18};
        //int[] a={10, 3, 20, 7, 30};
        //int[] a={30, 32, 31, 35, 36, 34, 37};
        int[] a={15, 9, 30, 10, 45, 7};
        int result=getdivbythreeangfive(a);
        System.out.println(result);
    }
    
}
