/*Return how many times the sign changes from positive to negative or negative to positive.
Input to the function:  [3, -2, -5, 4, 6, -1]
Return from the function:  3*/

package ArrayDpp;

public class Signchange 
{
    public static int getsignchangecount(int[] num)
    {

        if(num==null || num.length==0)
        {
            return -1;
        }

        int count=0;
        for(int i=1;i<num.length;i++)
        {
            if((num[i]<0 && num[i-1]>0)||((num[i]>0 && num[i-1]<0)))
            {
                count++;
            }
        }

        return count;
    }
    
    public static void main(String[] args)
    {
        
        //int[] a=null;
        //int[] a={3, -2, -5, 4, 6, -1};
        //int[] a={1,-1,2,-2};
        //int[] a={1,2,3,4};
        //int[] a={-1,-2,-3};
        //int[] a={-5,5};
        //int[] a={0,5,-3,0,4};
        int[] a={-1,2,-3,4,-5};
        int result=getsignchangecount(a);
        System.out.println(result);
    }
}
