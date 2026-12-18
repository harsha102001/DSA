import java.util.*;
public class Findsumoffour 
{
    public static int getSumOfNumberEndingWithDigit(int[] nums,int digit)
    {
        if(nums==null || nums.length==0)
        {
            return -1;
        }

        int sum=0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]%10==digit)
            {
                sum+=nums[i];
            }
        }
        return sum;

    }

    public static void main(String[] args)
    {
        int [] array={10,14,4,5};
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the digit to check");
        int digit=sc.nextInt();

        int result=getSumOfNumberEndingWithDigit(array,digit);

        System.out.println(result);

        sc.close();
    }
    
}
