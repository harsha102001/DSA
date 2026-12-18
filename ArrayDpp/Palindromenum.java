/*Return how many numbers are palindromes (read the same both ways, like 121).
Input to the function:  [121, 45, 7, 1331, 80]
Return from the function:  3*/

package ArrayDpp;

public class Palindromenum 
{
    public static int ispalindrome(int[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        for(int i=0;i<num.length;i++)
        {
            if(num[i]<0)
            {
                num[i]=-(num[i]);
            }
        }

        int count=0;

        for(int i=0;i<num.length;i++)
        {
            int n=num[i];
            int rev=0;
            while (n>0) 
            {
                rev=rev*10+(n%10);
                n=n/10;
            }
            if(rev==num[i])
            {
                count++;
            }

        }
        return count;
    }

    public static void main(String[] args)
    {
        int [] a={-121, 45, 7, 1331, 80};
        int result=ispalindrome(a);
        System.out.println(result);
    }

    
}
