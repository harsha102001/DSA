package Recurssion;

import java.util.Arrays;

public class Recursion 
{
    public static int fiboseries(int n)
    {
        if(n<=1)
        {
            return n;
        }

        else
        {
            int prev=fiboseries(n-1);
            int curr=fiboseries(n-2);
            int sum=prev+curr;
            return sum;

        }
    }

    public static int fiboserieswithmemorization(int n, int[] memo)
    {
        if(n<=1)
        {
            return n;
        }

        if(memo[n]!=-1)
        {
            return memo[n];
        }

        else
        {
            int prev=fiboserieswithmemorization(n-1,memo);
            int curr=fiboserieswithmemorization(n-2,memo);
            int sum=prev+curr;
            memo[n]=sum;
            return sum;

        }
    }
    

    public static void recursivePrint(int count) 
    {
        if(count==0)
        {
            return ;
        }
        System.out.println("recursive count= "+ count);
        recursivePrint(count-1);
        System.out.println("recursive count= "+ count);
        
    }

    public static int stepways(int n)
    {
        if(n<=1)
        {
            return 1;
        }

        int onestepprev=stepways(n-1);
        int twostepprev=stepways(n-2);
        int sum=onestepprev+twostepprev;
        return sum;
    }

    public static int stepwayswithmemorization(int n,int[] memo)
    {
        if(n<=1)
        {
            return 1;
        }

        if(memo[n]!=-1)
        {
            return memo[n];
        }

        int onestepprev=stepwayswithmemorization(n-1,memo);
        int twostepprev=stepwayswithmemorization(n-2,memo);
        int sum=onestepprev+twostepprev;
        memo[n]=sum;
        return sum;
    }

    

    public static void main(String[] args) {
        int count=5;
        recursivePrint(count);

        int size=10;
        int[] memo=new int[size+1];

        Arrays.fill(memo, -1);
        
        int result=fiboserieswithmemorization(size,memo);
        System.out.println(result);
        System.out.println(fiboseries(10));

        
        int stepcount=5;
        int[] stepmemo=new int[stepcount+1];

        Arrays.fill(stepmemo, -1);

        int stepresult=stepwayswithmemorization(stepcount, stepmemo);
        System.out.println(stepresult);
        System.out.println(stepways(5));

    }
}
