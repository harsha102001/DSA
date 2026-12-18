/*Return the number that is closest to the average of the array.
Input to the function:  [2, 9, 4, 15]
Return from the function:  9*/

package ArrayDpp;

public class Closesttoavgofarray 
{
    public static int getclosenumavgtoarray(int[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        int average=0;

        for(int i=0;i<num.length;i++)
        {
            average=average+num[i];
        }
        
        average=average/num.length;

        int closest=num[0];
        int diffrence=num[0]-average;
        if(diffrence<0)
        {
            diffrence=-(diffrence);
        }
        for(int i=1;i<num.length;i++)
        {
            int newclosestdiffrence=num[i]-average;
            if(newclosestdiffrence<0)
            {
                newclosestdiffrence=-(newclosestdiffrence);
            }
            if(diffrence>newclosestdiffrence)
            {
                closest=num[i];
                diffrence=newclosestdiffrence;
            }
            
        }
        return closest;
    }

    public static void main(String[] args)
    {
        //int[] a={2,9,4,15};
        //int[] a={10,20,30};
        int[] a={1,2,3,4,5};
        //int[] a={5,5,5};
        //int[] a={-10,-5,0,5,10};
        //int[] a={2,8};
        //int[] a={100};

        int result=getclosenumavgtoarray(a);
        System.out.println(result);
    }
    
}
