package ArrayDpp;

public class Diffofmaxandmin 
{
    public static int getdiffofmaxmin(int[] numbers)
    {
        if(numbers==null || numbers.length==0 || numbers.length==1)
        {
            return 0;
        }

        int largest=numbers[0];
        int smallest=numbers[0];
        int diffrence = 0;
        for(int i=1; i<numbers.length;i++)
        {
            if(numbers[i]>largest)
            {
                largest=numbers[i];
            }
        }

        for(int i=1;i<numbers.length;i++)
        {
            if(numbers[i]<smallest)
            {
                smallest=numbers[i];
            }
        }

        diffrence=largest-smallest;
        return diffrence;
    }
    
    public static void main(String[] args)
    {
        //int [] a={10};
        //int[] a=null;
        //int[] a={10,11,21,30};
        //int[] a={0,0,0,0,0,0};
        int[] a={0,-11,-13,15};
        int result=getdiffofmaxmin(a);
        System.out.println(result);
    }

}
