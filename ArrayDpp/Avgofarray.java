package ArrayDpp;

public class Avgofarray 
{
    public static double findavg(double[] num)
    {
        if(num==null || num.length==0)
        {
            return -1;
        }

        for(int i=0; i<num.length;i++)
        {
            if(num[i]<0)
            {
                return -1;
            }
        }

        double average = 0;
        for(int i=0; i<num.length;i++)
        {
            average+=num[i];
        }
        average=average/num.length;
        return average;
    }

    public static void main(String[] args)
    {
        //double [] arr={10};
        //double[] arr=null;
        //double[] arr={10,11,21,30};
        double[] arr={0,0,0,0,0,0};
        //double[] arr={0,-11,-13,15};
        //double[] arr={};
        double result=findavg(arr);
        System.out.println(result);

    }
    
}
