/*Return a new array where each number is replaced by the sum of its digits.
Input to the function:  [123, 45, 9]
Return from the function:  [6, 9, 9]*/

package ArrayDpp;

public class Sumofdigits 
{
    public static int[] getSumofdigit(int[] num)
    {
        if(num==null || num.length==0)
        {
            return new int[]{-1};
        }

        int[] arr=new int[num.length];
        int index=0;

        for(int i=0;i<num.length;i++)
        {
            int n=num[i];
            int sum=0;
            while (n>0) 
            {
                sum=sum+(n%10);
                n/=10;
            }
            arr[index]=sum;
            index++;
        }

        return arr;

    }

    public static void main(String[] main)
    {
        //int[] a={8000, 12000, 10500, 9000, 15000};
        int[] a={123,45,9};
        int []result=getSumofdigit(a);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
