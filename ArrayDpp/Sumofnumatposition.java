/*Return the sum of the numbers at positions 0, 2, 4 and so on.
Input to the function:  [10, 3, 20, 7, 30]
Return from the function:  60*/


package ArrayDpp;

public class Sumofnumatposition 
{
    public static int getsumatrequiredposition(int[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        int sum=0;

        for(int i=0;i<num.length;i++)
        {
            if(i%2==0)
            {
                sum=sum+num[i];
            }
        }
        return sum;

    }

    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,30};
        //int[] a={0,0,0,0,0,0};
        //int[] a={-11,0,37,15};
        //int[] a={40, 22, 35, 90, 18};
        int[] a={10, 3, 20, 7, 30};
        int result=getsumatrequiredposition(a);
        System.out.println(result);
    }

    
}
