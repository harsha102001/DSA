package ArrayDpp;

public class Countevenandodd 
{

    public static int[] evenodd(int[] a)
    {
        int evencount=0;
        int oddcount=0;
        if(a==null || a.length==0)
        {
            return new int[]{-1,-1};
        }
        for(int i=0; i<=a.length-1;i++)
        {
            if(i%2==0)
            {
                evencount+=1;
            }
            else
            {
                oddcount+=1;
            }
        }
        return new int[]{evencount,oddcount};
    }



    public static void main(String[] args)
    {
        //int[] a={2,3,8,10,5,7,6};
        //int[] a={};
        //int[] a={-1,-2,-10,-7,-8,-10};
        //int[] a={0,0,0,0,0,0,0};
        int[] a=null;
        int [] result=evenodd(a);
        System.out.println("Number of Even numbers= "+result[0]+"\n"+"Number of Odd numbers= "+result[1]);

    }
    
}
