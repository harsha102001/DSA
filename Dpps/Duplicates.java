public class Duplicates 
{
    public static int findduplicates(int[] nums)
    {
        for(int i=0; i<nums.length-1;i++)
        {
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[i]==nums[j])
                {
                    return nums[i];
                }
            }
        }
        return -1;
    }

    public static int findduplicatesOn(int[] nums)
    {
        int l=1;
        int c=0;
        int a=nums[c];
        for(int i=c+1; i<nums.length;i++,c++)
        {
                if(nums[i]==a)
                {
                    return a;
                }
            
        }
        return -1;

    }

    

    public static void main(String[] args)
    {
        int[] a={1,2,5,6,5};
        int result=findduplicates(a);
        //System.out.println(result);

        int result2=findduplicatesOn(a);
        System.out.println(result2);
    }
    
}
