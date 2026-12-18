/*Given daily step counts, return how many days crossed 10,000 steps and the best day's steps,
as [days, best].
Input to the function:  [8000, 12000, 10500, 9000, 15000]
Return from the function:  [3, 15000] */

package ArrayDpp;

public class Stepcount 
{
    public static int[] getStepCount(int[] num)
    {
        if(num==null || num.length==0)
        {
            return new int[]{-1};
        }

        int max=num[0];
        int best=0;
        for(int i=0;i<num.length;i++)
        {
            if(num[i]>10000)
            {
                best++;
            }

            if(num[i]>max)
            {
                max=num[i];
            }
        }

        return new int[]{best,max};
    }

    public static void main(String[] main)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,30};
        //int[] a={0,0,0,0,0,0};
        //int[] a={-10,-11,-4,-20,-1};
        //int[] a={-11,0,37,15};
        //int[] a={40, 22, 35, 90, 18};
        //int[] a={10, 3, 20, 7, 30};
        //int[] a={4, 7, 10, 3};
        int[] a={8000, 12000, 10500, 9000, 15000};
        int []result=getStepCount(a);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
