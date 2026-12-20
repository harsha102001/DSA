package Twodarray;

public class Twodarraymultiplication 
{
    public static int[][] matrixMultiplication(int[][] arr,int[][] arr2)
    {
        int[][] temp=new int[arr.length][arr[0].length];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                for(int k=0;k<arr[i].length;k++)
                {
                    temp[i][j]+=arr[i][k]*arr2[k][j];
                }

            }

        }
        return temp;
    }


    public static int luckyNumbers(int[][] matrix) 
    {
        int num=0;
        for(int i=0;i<matrix.length;i++)
        {
            for(int j=0;j<matrix[i].length;j++)
            {
                int r=matrix[i].length-1;
                int l=matrix.length-1;

                while(r>0 && l>0)
                {
                    if((matrix[i][j]<matrix[i][r])&&matrix[i][j]>matrix[l][j])
                    {
                        num=matrix[i][j];
                    }
                    else
                    {
                        break;
                    }
                    l--;
                    r--;
                }

            }
        } 
        return num;  
    }


    public static void display(int[][] arr)
    {

        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args)
    {
        int[][] arr1={{3,5,9},{7,6,2},{4,8,1}};
        int[][] arr2={{1,0,0},{0,1,0},{0,0,1}};

        int[][] result=matrixMultiplication(arr1, arr2);
        display(result);


        int[][] a={{3,7,8},{9,11,13},{15,16,17}};
        int r=luckyNumbers(a);
        System.out.println(r);
    }
    
}
