package Twodarray;
public class Twodarrayproblevel3 
{
    public static void displayboundarelem(int[][] arr)
    {
        
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[0].length/2==j && arr.length/2==i)
                {
                    continue;
                }
                else{
                    System.out.print(arr[i][j]+" ");
                }
                
            }
            System.out.println();
        }
    }

    public static void displayboundarelem2(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(i==0 || i==arr.length-1 || j==0 || j==arr[i].length-1)
                {
                    System.out.print(arr[i][j]+" ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }


    public static void displaycornerelem(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if((i==0&&(j==0||j==arr[i].length-1)) || (i==arr.length-1&&(j==0||j==arr[i].length-1)))
                {
                    System.out.print(arr[i][j]+" ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }


    //Transpose of matrix
    public static int[][] transpose(int[][] arr)
    {
        int[][] temp=new int[arr[0].length][arr.length];
        for(int j=0;j<arr[0].length;j++)
        {
            for(int i=0;i<arr.length;i++)
            {
                temp[j][i]=arr[i][j];
            }
        }
        return temp;

    }


    public static void main(String[] args)
    {
        int [][] a={{3,5,9},{7,6,2},{4,8,1}};
        int[][] b={{1,2,3,4},{5,6,7,8},{9,10,11,12}};
        displayboundarelem2(a);
        System.out.println();
        displayboundarelem2(b);

        System.out.println();
        displaycornerelem(a);

        System.out.println();
        int[][] result=transpose(b);
        for(int i=0;i<result.length;i++)
        {
            for(int j=0;j<result[0].length;j++)
            {
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
        

    }

    
}
