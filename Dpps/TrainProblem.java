public class TrainProblem 
{
    public static int partition(int[] arr,int l,int h)
    {
        int pivot=arr[l];
        int i=l;
        int j=h;

        while(i<j)
        {
            while (i<=h && arr[i]<=pivot)
            {
                i++;
            }
            while(j>=l&& arr[j]>pivot)
            {
                j--;
            }

            if(i<j)
            {
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        arr[l]=arr[j];
        arr[j]=pivot;

        return j;

    }
    public static void quicksort(int[] arr,int l, int h)
    {
        if(l<h) 
        {
            int p=partition(arr,l,h);
            quicksort(arr, l, p-1);
            quicksort(arr, p+1, h);
            
        }

    }
    public static int getMaxPlatforRequired(int[] arrival, int[] departure)
    {
        int i=0;
        int j=0;
        int count=0;
        int maxCount=0;

        while (i<arrival.length&& j<departure.length)
        {
            if(arrival[i]<=departure[j])
            {
                count++;
                i++;
            }

            else
            {
                count--;
                j++;
            }

            if(count>maxCount)
            {
                maxCount=count;
            }
            
        }
        return maxCount;
    }
    public static void main(String[] args)
    {
        //int[] arrival={900, 940, 950, 1100, 1500, 1800};
        //int[] departure={910, 1200, 1120, 1130, 1900, 2000};

        //int[] arrival={900, 1000, 1100, 1200};
        //int[] departure = {930, 1030, 1130, 1230};

        //int[] arrival={900, 910, 920, 930};
        //int[] departure = {1000, 1010, 1020, 1030};

        //int[] arrival= {900, 940, 950};
        //int[] departure = {940, 950, 1000};

        // int[] arrival   = {900, 940, 950, 1100, 1500, 1800};
        // int[]departure = {910, 1200, 1120, 1130, 1900, 2000};

        int[] arrival={1030, 1040, 1050, 1055, 1110, 1130};
        int[] departure={1035,1050, 1055, 1130, 1140, 1150};

        int l=0;
        int h=arrival.length-1;

        quicksort(arrival, l, h);
        quicksort(departure, l, h);

        int result=getMaxPlatforRequired(arrival, departure);
        System.out.println(result);
    }
    
}
