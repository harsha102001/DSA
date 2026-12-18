/*Return true if the numbers are in increasing order, otherwise false.
Input to the function:  [2, 5, 9, 14]
Return from the function:  true*/

package ArrayDpp;

public class Incresingorder 
{
    public static boolean isincreasing(int[] num)
    {
        if(num==null || num.length==0)
        {
            return false;
        }

        boolean flag=true;
        for(int i=0;i<num.length-1;i++)
        {
            int j=i+1;
            if(num[j]<num[i])
            {
                flag=false;
                break;
            }
        }
        return flag;
    }

    public static void main(String[] aregs)
    {
        int[] a={2, 5, 9, 14};
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,51};
        //int[] a={0,0,0,0,0,0};
        //int[] a={99,80};
        //int[] a={5, -3, 8, -1, 0};
        boolean result=isincreasing(a);
        System.out.println(result);

    }
    
}
