/*Given marks of a class, return how many students passed. Pass mark is 35.
Input to the function:  [40, 22, 35, 90, 18]
Return from the function:  3*/

package ArrayDpp;

public class Paas 
{
    public static int findpass(int[] marks)
    {
        if(marks==null || marks.length==0)
        {
            return -1;
        }

        int count=0;

        for(int i=0;i<marks.length;i++)
        {
            if(marks[i]>=35)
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
        //int[] a={0,-11,37,15};
        int[] a={40, 22, 35, 90, 18};
        int result=findpass(a);
        System.out.println(result);
    }

    
    
}
