package Leetcodequestion;

public class Testgiftshop 
{
    public static void findPair(int[] price, int budget) 
    {

        int left = 0;
        int right = price.length - 1;

        while (left < right) 
        {
            int sum = price[left] + price[right];

            if (sum == budget) 
            {
                System.out.println(left + " " + right);
                return;
            }
            else if (sum < budget) 
            {
                left++;
            }
            else 
            {
                right--;
            }
        }

        System.out.println("-1");
    }

    public static void main(String[] args) 
    {

        int[] price = {2, 7, 11, 15, 20};
        int budget = 9;

        findPair(price, budget);
    }
}

