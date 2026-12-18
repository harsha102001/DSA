/*Return the sum of the first and the last number.
Input to the function:  [7, 3, 9, 4]
Return from the function:  11*/

package ArrayDpp;

public class Sumoffirstandlast 
{
    public static int getsumoffirstandlast(int[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        int firstnum=num[0];
        int lastnum=num[num.length-1];

        return firstnum+lastnum;
    }

    public static void main(String[] args)
    {
        //int[] a={2, 5, 9, 14};
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,51};
        //int[] a={0,0,0,0,0,0};
        //int[] a={99,80};
        //int[] a={5, -3, 8, -1, 0};
        int[] a={7, 3, 9, 4};
        int result=getsumoffirstandlast(a);
        System.out.println(result);
    }
    
}
