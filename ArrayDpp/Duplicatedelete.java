/*Return the numbers in the first array that are not present in the second array.
Input to the function:  [1, 4, 6, 8, 10] and [4, 8, 12]
Return from the function:  [1, 6, 10]*/
package ArrayDpp;

public class Duplicatedelete 
{
    public static int[] getDuplicate(int[] num1,int[] num2)
    {
        if(num1==null || num1.length==0 || num2==null || num2.length==0)
        {
            return new int[]{-1};
        }

        int count=0;
        for(int i=0;i<num1.length;i++)
        {
            boolean flag=true;

            for(int j=0;j<num2.length;j++)
            {
                if(num1[i]==num2[j])
                {
                    flag=false;
                }

            }
            if(flag)
            {
                count++;
            }
            
        }

        int[] arr=new int[count];
        int index=0;

        for(int i=0;i<num1.length;i++)
        {
            boolean flag=true;

            for(int j=0;j<num2.length;j++)
            {
                if(num1[i]==num2[j])
                {
                    flag=false;
                    break;
                }

            }
            if(flag)
            {
                arr[index]=num1[i];
                index++;
            }
            
        }
        return arr;

    }

    public static void main(String[] args)
    {
        int[] a={1, 4, 6, 8, 10};
        int[] b={4, 8, 12};
        int[] result=getDuplicate(a, b);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }

    }
    
}
