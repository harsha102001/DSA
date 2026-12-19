package SortingAndSearchingAlgorithms;
public class InsertionSort 
{

    public static void insertionsort(int[] num)
    {
        for(int i=1;i<num.length;i++)
        {
            int key=num[i];
            int j;
            for(j=i-1;j>=0;j--)
            {
                if(num[j]>key)
                {
                    num[j+1]=num[j];
                }
                else
                {
                    break;
                }
            }
            num[j+1]=key;
        }

        for(int i=0;i<num.length;i++)
        {
            System.out.print(num[i]+ " ");
        }
        

    } 
    public static void main(String[] args)
    {
        int [] a={100,2,200,400,600,10};
        insertionsort(a);
        
    }
    
}
