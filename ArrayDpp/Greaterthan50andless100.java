/*Return all numbers that are greater than 50 and less than 100.
Input to the function:  [45, 67, 100, 52, 99, 120, 50]
Return from the function:  [67, 52, 99]*/

package ArrayDpp;

public class Greaterthan50andless100 
{
    public static int[] getgraterandlesser(int[] num)
    {
        if(num==null || num.length==0)
        {
            return new int[]{-1};
        }

        int count = 0;
        for (int i = 0; i < num.length; i++) 
        {
            if (num[i] > 50 && num[i] < 100) 
            {
                count++;
            }
        }

        if(count==0)
        {
            return new int[]{-1};
        }

        int [] arr= new int[count];
        int index=0;

        for(int i=0; i<num.length; i++)
        {
            if(num[i]>50 && num[i]<100)
            {
                arr[index]=num[i];
                index++;
            }
        }

        return arr;
    }


    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        int[] a={10,11,21,51};
        //int[] a={0,0,0,0,0,0};
        //int[] a={99,80};
        int []result=getgraterandlesser(a);
        for(int i=0;i<result.length;i++)
        {
            System.out.println(result[i]);
        }
        
    }
}
