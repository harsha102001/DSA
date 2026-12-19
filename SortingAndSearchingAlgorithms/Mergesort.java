package SortingAndSearchingAlgorithms;
public class Mergesort 
{
    public static void merge(int[] a,int l,int h,int mid)
    {
        int[] temp=new int[h-l+1];

        int i = l;
        int j = mid+1;
        int k = 0;

        while(i<=mid &&j<=h)
        {
            if(a[i]<=a[j])
            {
                temp[k]=a[i];
                i++;
            }
            else
            {
                temp[k]=a[j];
                j++;
            }
            k++;
        }

        while(i<=mid)
        {
            temp[k]=a[i];
            i++;
            k++;
        }

        while(j<=h)
        {
            temp[k]=a[j];
            j++;
            k++;
        }

        //copy from temp to original

        for(i=l,k=0;i<=h;i++,k++)
        {
            a[i]=temp[k];
        }

    }
    public static void mergesort(int[] a,int l,int h)
    {
        if(l>=h)
        {
            return;
        }
        int mid=l+((h-l)/2);
        mergesort(a,l,mid);
        mergesort(a,mid+1,h);
        merge(a,l,h,mid);
    }
    public static void main(String[] args)
    {
        //int[] a={10,4,8,5,6,3,7,2,1};
        //int[] a={7,5,3,2,6,5,4,8,9,6,1};
        int[] a={9,8,7,6,5,4,3,2,1,0};
        
        int l=0;
        int h=a.length-1;
        mergesort(a,l,h);
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
    
}
