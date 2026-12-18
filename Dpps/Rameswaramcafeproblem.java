public class Rameswaramcafeproblem 
{
    public static void gethowmanyseatrequired(int[] arr)
    {
        int[] departure=new int[arr.length];

        for(int i=0;i<arr.length;i++)
        {
            departure[i]=arr[i]+10;
        }

        int count=0;

        int i=0;
        int j=0;

        while(i<arr.length&&j<arr.length)
        {
            if(arr[i]<departure[j])
            {
                count++;
                i++;
            }

            else
            {
                count--;
                j++;
            }
        }
        System.out.println(count);
    }

    public static void main(String[] args) 
    {
        int[] arr={0600,0600,0601,0601,0601,0615,0616,0616,0617,0617};
        gethowmanyseatrequired(arr);
        
    }
    
}
