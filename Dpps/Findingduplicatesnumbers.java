public class Findingduplicatesnumbers 
{
    public static int[] getduplicates(int[] arr)
    {
        int max=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }

        int[] hash = new int[max];
        for(int i=0;i<arr.length;i++)
        {
            hash[arr[i]]=hash[arr[i]]+1;
        }

        int count=0;
        for(int i=0;i<hash.length;i++)
        {
            if(hash[i]>1)
            {
                count++;
            }
        }

        int k=0;
        int[] finalarr=new int[count];
        for(int i=0;i<hash.length;i++)
        {
            if(hash[i]>1)
            {
                finalarr[k]=i;
                k++;
            }
        }

        return finalarr;
    }

    public static void main(String[] args) {
        int[] arr={2,3,500,2,500,4};
        //int[] arr={3,0,3,2};
        int[] result=getduplicates(arr);

        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
    }
    
}
