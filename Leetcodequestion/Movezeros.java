package Leetcodequestion;

public class Movezeros 
{
    public static int[] move(int[] n)
    {
        int w=0;
        for(int i=0;i<n.length;i++)
        {
            if(n[i]!=0)
            {
                n[w]=n[i];
                w++;
            }
        }

        for(int i=w;i<n.length;i++)
        {
            n[i]=0;
        }

        return n;
    }

    public static void main(String[] args) {
        int[] n={3,1,3,3,12};
        int[] r=move(n);

        for(int i=0;i<r.length;i++)
        {
            System.out.println(r[i]);
        }
    }
    
}
