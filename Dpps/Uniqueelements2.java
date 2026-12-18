public class Uniqueelements2 
{
    public static void replaceDuplicateElementByZeros(int[] nums)
    {
        if(nums==null || nums.length<=1)
        {
            return ;
        }

        int writeindex=0;
        for(int readindex=1;readindex<nums.length;readindex++)
        {
            if(nums[readindex]==nums[readindex-1])
            {
                continue;
            }
            else
            {
                nums[writeindex]=nums[readindex-1];
                writeindex++;
            }
        }

        if(writeindex==0)
        {
            nums[writeindex]=nums[0];
            writeindex++;
        }

        while (writeindex < nums.length) 
        {
            nums[writeindex]=0;
            writeindex++;    
        }
        return;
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
        int [] array={1,2,3,4,4};
        //int [] array={1,2,3,3,3,4,6,6};
        //int [] array={1,1,1,1,1};
        //int [] array={-1,-2,-2,-3};
        replaceDuplicateElementByZeros(array);
        printarray(array);
          
    }
    
}
