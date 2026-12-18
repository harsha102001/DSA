/*Given runs scored in each over of a cricket match, return the over number (starting from 1) with
the most runs.
Input to the function:  [6, 12, 4, 15, 9]
Return from the function:  4*/
package ArrayDpp;

public class Cricketmatch
{
    public static int getthemostrun(int[] score)
    {
        if(score==null || score.length==0)
        {
            return -1;
        }

        for(int i=0;i<score.length;i++)
        {
            if(score[i]<0)
            {
                return -1;
            }
        }

        int max=score[0];
        int index=0;
        for(int i=0;i<score.length;i++)
        {
            if(score[i]>max)
            {
                max=score[i];
                index=i+1;
            }
        }
        return index;

    }

    public static void main(String[] args)
    {
        
        //int[] a=null;
        //int[] a={3, -2, -5, 4, 6, -1};
        //int[] a={1,-1,2,-2};
        //int[] a={1,2,3,4};
        //int[] a={-1,-2,-3};
        //int[] a={-5,5};
        //int[] a={0,5,-3,0,4};
        int[] a={6, 12, 4, 15, 9};
        int result=getthemostrun(a);
        System.out.println(result);
    }
    
}
