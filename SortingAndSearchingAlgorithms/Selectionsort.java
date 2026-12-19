package SortingAndSearchingAlgorithms;
public class Selectionsort 
{
    public static void getsortedarray(int[] num)
    {
        for(int i=0;i<num.length;i++)
        {
            int currmin=num[i];
            int minindex=i;

            for(int j=i+1;j<num.length;j++)
            {
                if(currmin>num[j])
                {
                    currmin=num[j];
                    minindex=j;
                }
                
            }
            int temp=num[i];
            num[i]=currmin;
            num[minindex]=temp;
        }

        for(int i=0;i<num.length;i++)
        {
            System.out.print(num[i]+" ");
        }
        
    }

    public static void main(String[] args)
    {
        //int[] a={5,4,3,2,1};
        int[] a={5,1,7,2,8};
        getsortedarray(a);
    }
    
}
