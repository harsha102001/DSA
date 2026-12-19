package SortingAndSearchingAlgorithms;
public class Quicksort 
{
    public static void quicksort(int [] arr, int l, int h)
    {
        if(l<h)
        {
            int p=sorting(arr, l, h);
            quicksort(arr, l, p-1);
            quicksort(arr, p+1, h);
        }

    }

    public static int sorting(int [] arr, int l, int h)
    {
        int pivot=arr[l];
        int i=l;
        int j=h;
        int temp;

        while(i<j)
        {
            while(i<h && arr[i]<=pivot)
            {
                i++;
            }
            while (j>l && arr[j]>pivot) 
            {
                j--;
            }
            
            if(i<j)
            {
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            
        }
        arr[l]=arr[j];
        arr[j]=pivot;

        return j;
        
    }
    public static void main(String[] args)
    {
        //int[] arr={50,80,20,70,30,60,10,40};
        int[] arr={8,7,6,5,5,4,3,2,1};
        int l=0;
        int h=arr.length-1;
        quicksort(arr,l,h);
        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    
}
