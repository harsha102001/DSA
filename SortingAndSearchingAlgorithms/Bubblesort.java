package SortingAndSearchingAlgorithms;
public class Bubblesort 
{
    public static void getsortedarray(int[] num)
    {
        for(int i=0;i<num.length;i++)
        {
            for(int j=0;j<num.length-1;j++)
            {
                if(num[j]>num[j+1])
                {
                    int temp=num[j];
                    num[j]=num[j+1];
                    num[j+1]=temp;
                }
            }
        }

        for(int i=0;i<num.length;i++)
        {
            System.out.print(num[i]+" ");
        }
        
    }

    public static void main(String[] args)
    {
        int[] a={5,4,3,6,1};
        getsortedarray(a);
    }
    
}
