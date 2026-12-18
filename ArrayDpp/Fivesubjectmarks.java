/*Given Ravi's and Sita's marks in the same five subjects, return in how many subjects Ravi scored
more than Sita.
Input to the function:  [78, 65, 90, 55, 82] and [70, 80, 85, 60, 82]
Return from the function:  2*/
package ArrayDpp;

public class Fivesubjectmarks 
{
    public static int gethighestscore(int[] marks1,int[] marks2)
    {

        if((marks1==null || marks1.length==0)||(marks2==null || marks2.length==0))
        {
            return -1;
        }

        if(marks1.length != marks2.length)
        {
            return -1;
        }

        for(int i=0;i<marks1.length;i++)
        {
            if(marks1[i]<0)
            {
                return -1;
            }

            if(marks2[i]<0)
            {
                return -1;
            }
        }

        int count=0;

        for(int i=0;i<marks1.length;i++)
        {
            if(marks1[i]>marks2[i])
            {
                count++;
            }

        }
        return count;
    }

    public static void main(String[] args)
    {
        
        //int[] a={78, 65, 90, 55, 82};
        //int[] b={70, 80, 85, 60, 82};
        
        //int[] a=null;
        //int[] b={78, 65, 90, 55, 82};
        
        //int[] a={78, 65, 90, 55, 82};
        //int[] b=null;

        //int[] a={};
        //int[] b={78, 65, 90, 55, 82};

        //int[] a={78, 65, 90, 55, 82};
        //int[] b={};

        int[] a={78, 65, 90, 55, 82};
        int[] b={70, 80, 85, 60, 82};

        int result=gethighestscore(a,b);
        System.out.println(result);
    }
    
}
