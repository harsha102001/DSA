/*Given three arrays, return the average of each array as a new array.
Input to the function:  [10, 20, 30], [5, 15] and [8, 8, 8, 8]
Return from the function:  [20, 10, 8]*/
package ArrayDpp;

public class Averageofeacharray 
{
    public static int[] getaverageofeacharray(int[] num1,int[] num2,int[] num3)
    {
        if(num1==null || num1.length==0 || num2==null ||num2.length==0 || num3==null ||num3.length==0 )
        {
            return new int[]{-1};
        }

        int average1=0;
        int average2=0;
        int average3=0;

        int[] arr=new int[3];


        if(num1.length==num2.length && num1.length==num3.length)
        {
            for(int i=0;i<num1.length;i++)
            {
                average1=average1+num1[i];
                average2=average2+num2[i];
                average3=average3+num3[i];
            }
        }

        else
        {
            for(int i=0;i<num1.length;i++)
            {
                average1=average1+num1[i];
            }

            for(int i=0;i<num2.length;i++)
            {
                average2=average2+num2[i];
            }

            for(int i=0;i<num3.length;i++)
            {
                average3=average3+num3[i];
            }

        }

        average1=average1/num1.length;
        average2=average2/num2.length;
        average3=average3/num3.length;

        int index=0;

        while(index<3)
        {
            if(index==0)
            {
                arr[index]=average1;
            }
            else if(index==1)
            {
                arr[index]=average2;
            }
            else
            {
                arr[index]=average3;

            }
            index++;
        }
        for(int i=0;i<arr.length;i++)
        {
            
        }

        return arr;
        
    }

    public static void main(String[] args)
    {
        int[] a={10, 20, 30};
        int[] b={5, 15};
        int[] c={8, 8, 8, 8};
        int[] result=getaverageofeacharray(a, b, c);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
    }
    
}
