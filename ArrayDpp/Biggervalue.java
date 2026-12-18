/*Given two arrays of the same length, return a new array with the bigger number at each position.
Input to the function:  [4, 9, 2, 7] and [6, 3, 8, 7]
Return from the function:  [6, 9, 8, 7]*/

package ArrayDpp;

public class Biggervalue 
{
    public static int[] getbiggervalue(int[] num1,int[] num2)
    {
        if((num1==null || num1.length==0)||(num2==null || num2.length==0))
        {
            return new int[]{-1};
        }

        if(num1.length != num2.length)
        {
            return new int[]{-1};
        }

        int[] arr=new int[num1.length];

        for(int i=0;i<num1.length;i++)
        {
            if(num1[i]>num2[i])
            {
                arr[i]=num1[i];
            }

            else
            {
                arr[i]=num2[i];
            }

        }
        return arr;
    }

    public static void main(String[] args)
    {
        int[] a={4, 9, 2, 7};
        int[] b={6, 3, 8, 7};
        int[] result=getbiggervalue(a, b);

        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
    }
    
}
