package Leetcodequestion;

public class Searchinsertinposition 
{
    public static int insert(int[] nums,int key)
    {
        int l=0;
        int r=nums.length-1;
        while (l<=r) 
        {
            int mid=l+(r-1)/2;

            if(nums[mid]==key)
            {
                return mid;
            }
            else if(key>nums[mid])
            {
                l=mid+1;
            }
            else
            {
                r=mid-1;
            }
            
        }
        return l;
    }

    public static int in(int[] nums, int key)
    {
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==key)
            {
                return i;
            }
        }

        if(nums[0]>key)
        {
            return 0;
        }

        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]<key && key<nums[i+1])
            {
                return i+1;
            }
        }
        return nums.length;
    }

    public static void main(String[] args) {
        int[] n={2,3,5,6};
        int r=in(n, 1);
        System.out.println(r);
    }
    
}
