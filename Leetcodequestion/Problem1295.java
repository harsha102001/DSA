/*Input: nums = [12,345,2,6,7896]
Output: 2
Explanation: 
12 contains 2 digits (even number of digits). 
345 contains 3 digits (odd number of digits). 
2 contains 1 digit (odd number of digits). 
6 contains 1 digit (odd number of digits). 
7896 contains 4 digits (even number of digits). 
Therefore only 12 and 7896 contain an even number of digits.*/

package Leetcodequestion;

public class Problem1295 
{

    public static void getcountofdigit(int[] num)
    {
        int count=0;
        
        for(int i=0;i<num.length;i++)
        {
            int n=num[i];
            int digitcount=0;

            while (n>0) 
            {
                n/=10;
                digitcount++;
            }

            if(digitcount%2==0)
            {
                count++;
            }
        }

        System.out.println(count);

        
            
    }

    public static void main(String[] args)
    {
        int [] a={12,345,2,6,7896};
        getcountofdigit(a);
    }
    
}
