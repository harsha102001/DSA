/*Given a week of temperatures, return how many days were hotter than the day before.
Input to the function:  [30, 32, 31, 35, 36, 34, 37]
Return from the function:  4  */

package ArrayDpp;

public class Weektemp 
{
    public static int gettempgreater(int[] temperatures)
    {
        if(temperatures==null || temperatures.length==0)
        {
            return -1;
        }

        int count=0;

        for(int i=0;i<temperatures.length-1;i++)
        {
            
            int j=i+1;
            if(temperatures[j]>temperatures[i])
            {
                count++;
            }
            
        }

        return count;
    }

    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,30};
        //int[] a={0,0,0,0,0,0};
        //int[] a={-10,-11,-4,-20,-1};
        //int[] a={-11,0,37,15};
        //int[] a={40, 22, 35, 90, 18};
        //int[] a={10, 3, 20, 7, 30};
        int[] a={30, 32, 31, 35, 36, 34, 37};
        int result=gettempgreater(a);
        System.out.println(result);
    }
    
}
