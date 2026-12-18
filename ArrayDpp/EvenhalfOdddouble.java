/*Return a new array where every odd number is doubled and every even number is halved.
Input to the function:  [4, 7, 10, 3]
Return from the function:  [2, 14, 5, 6]*/

package ArrayDpp;

public class EvenhalfOdddouble 
{
    public static int[] getOddDoubleEvenHalf(int[] num)
    {
        if(num==null || num.length==0)
        {
            return new int[]{-1};
        }

        int[] arr=new int[num.length];
        int index=0;
        for(int i=0;i<num.length;i++)
        {
            if(num[i]%2==0)
            {
                arr[index]=num[i]/2;
            }
            else
            {
                arr[index]=num[i]*2;
            }
            index++;
        }
        return arr;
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
        int[] a={4, 7, 10, 3};
        int []result=getOddDoubleEvenHalf(a);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i] + " ");
        }
    }    
}
