public class Printvaluesrecursion 
{
    public static void getfibonaci(int n,int previous,int current)
    {
        if(n<0)
        {
            return;
        }

        else
        {
            System.out.print(previous+" ");
            int sum=previous+current;
            previous=current;
            current=sum;
            getfibonaci(n-1,previous,current);
        }
    }

    public static void printnumbersfrom0ton(int n)
    {
        if(n<0)
        {
            return;
        }
        else
        {
            printnumbersfrom0ton(n-1);
            System.out.println(n);
            
        }
    }

    public static void printnumbersfromnto0(int n) 
    {
        if(n<0)
        {
            return;
        }
        else
        {
            printnumbersfromnto0(n-1);
            System.out.println(n);
            
            
        }

    }

    public static void main(String[] args)
    {
        int n=10;
        printnumbersfrom0ton(n);

        System.out.println();

        printnumbersfromnto0(n);
        
        System.out.println();

        int fib=10;
        int a=0;
        int b=1;
        getfibonaci(fib, a, b);
        
    }
    
}
