/*Return the array with every negative number replaced by 0.
Input to the function:  [5, -3, 8, -1, 0]
Return from the function:  [5, 0, 8, 0, 0]*/

package ArrayDpp;

public class Negetivebyzero 
{
    public static int[] getgraterandlesser(int[] num)
    {
        if(num==null || num.length==0)
        {
            return new int[]{-1};
        }


        for(int i=0; i<num.length; i++)
        {
            if(num[i]<0)
            {
                num[i]=0;
            }
        }

        return num;
    }


    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,51};
        //int[] a={0,0,0,0,0,0};
        //int[] a={99,80};
        int[] a={5, -3, 8, -1, 0};
        int []result=getgraterandlesser(a);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
        
    }
    
}
