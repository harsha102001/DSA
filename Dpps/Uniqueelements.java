
public class Uniqueelements 
{

    public static void replaceDuplicateElementByZeros(int[] nums)
    {
        if(nums==null || nums.length<=1)
        {
            return;
        }

        int writeindex=0;
        for(int readindex=1;readindex<nums.length;readindex++)
        {
            if(nums[readindex]!=nums[writeindex])
            {
                writeindex++;
                nums[writeindex]=nums[readindex];
            }
        }


        for(int i=writeindex+1;i<nums.length;i++)
        {
            nums[i]=0;
        }

    }

    public static void printarray(int[] array)
    {
        if(array==null)
        {
            return ;
        }
        for(int i=0;i<array.length;i++)
        {
            System.out.print(array[i]+" ");
            
        } 
    }

     public static void main(String[] args)
    {
        //int [] array={1,2,3,4,4,5};
        //int [] array={1,2,3,3,3,4,6,6};
        int [] array={1,1,1,1,1};
        //int [] array={-1,-2,-2,-3};
        replaceDuplicateElementByZeros(array);
        printarray(array);
        
    }
    
}
