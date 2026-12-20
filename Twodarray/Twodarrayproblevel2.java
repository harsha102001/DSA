package Twodarray;
public class Twodarrayproblevel2 
{
    //Q1 Printing sum of 2d array

    public static int getSumOfMatrix(int[][] arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                sum=sum+arr[i][j];
            }

        }
        return sum;
    }

    // Q2 printing max number of array

    public static int getMaxOfMatrix(int[][] arr)
    {
        int max=arr[0][0];
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(max<arr[i][j])
                {
                    max=arr[i][j];
                }
            }

        }
        return max;
    }

    // Q3 printing min number of array

    public static int getMinOfMatrix(int[][] arr)
    {
        int min=arr[0][0]; // Intger.Max_value
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(min>arr[i][j])
                {
                    min=arr[i][j];
                }
            }

        }
        return min;
    }

    // Q4 printing even and odd count of 2d array

    public static int[] getCountOfEvenOddOfMatrix(int[][] arr)
    {
        int oddCount=0;
        int evenCount=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j]%2==0)
                {
                    evenCount++;
                }
                else
                {
                    oddCount++;
                }
            }

        }
        return new int[]{evenCount,oddCount};
    }

    // Q5 search element in 2d array
    public static boolean isKeyPresent(int[][] arr,int key)
    {
        
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                if(arr[i][j]==key)
                {
                    System.out.println("Element found at row "+ i+" Column "+j);
                    return true;
                }
            }

        }
        return false;
    }

    //Q6 sum of main daignol
    public static int getSumOfMainDiagnolMatrix(int[][] arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            {
                sum=sum+arr[i][i];
            }

        }
        return sum;
    }

    //Q7 sum of secondary daignol
    public static int getSumOfSecondaryDiagnolMatrix(int[][] arr)
    {
        int sum=0;
        int j=arr[0].length-1;
        for(int i=0;i<arr.length;i++)
        {
            {
                sum=sum+arr[i][j];
                j--;
            }

        }
        return sum;
    }

    //Q8 Row sum
    public static int[] getRowSumOfMatrix(int[][] arr)
    {
        int[] temp=new int[arr.length];
        for(int i=0;i<arr.length;i++)
        {
            int sum=0;
            for(int j=0;j<arr[i].length;j++)
            {
                sum+=arr[i][j];
            }
            temp[i]=sum;
        }
        return temp;
    }

    //Q9 Col sum
    public static int[] getColSumOfMatrix(int[][] arr)
    {
        int[] temp=new int[arr.length];
        for(int j=0;j<arr[0].length;j++)
        {
            int sum=0;
            for(int i=0;i<arr.length;i++)
            {
                sum+=arr[i][j];
                temp[j]=sum;
            }
        }
        
        return temp;
    }

     //Q10 reversing row number

    public static int[][]  getSwapOfRowofMatrix(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            int l=0;
            int r=arr[i].length-1;
            while (l<r) 
            {
                int temp=arr[i][l];
                arr[i][l]=arr[i][r];
                arr[i][r]=temp;
                l++;
                r--;
            }

        }
        return arr;

    } 

     //Q11 reversing col number

    public static void  getSwapOfColofMatrix(int[][] arr)
    {
        for(int i=arr.length-1;i>=0;i--)
        {
            for(int j=0;j<arr.length;j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }


    }



    public static void main(String[] args)
    {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        int result=getSumOfMatrix(arr);
        System.out.println("Sum of matrix or 2d array is: "+result);

        System.out.println();
        int result1=getMaxOfMatrix(arr);
        System.out.println("Maximum number in 2d array is: "+result1);

        System.out.println();
        int result2=getMinOfMatrix(arr);
        System.out.println("Minimum number in 2d array is: "+result2);

        System.out.println();
        int[] result3=getCountOfEvenOddOfMatrix(arr);
        System.out.println("Even count in 2d array is: "+result3[0]+"\n"+"Odd count in 2d array is: "+result3[1]);
    
        System.out.println();
        boolean result4=isKeyPresent(arr, 2);
        if(result4==false)
        {
            System.out.println("Key not found");
        }

        System.out.println();
        int result5=getSumOfMainDiagnolMatrix(arr);
        System.out.println("Main diagnol sum in 2d array is : "+result5);

        System.out.println();
        int result6=getSumOfSecondaryDiagnolMatrix(arr);
        System.out.println("Secondary diagnol sum in 2d array is : "+result6);

        System.out.println();
        int[] result7=getRowSumOfMatrix(arr);
        for(int i=0;i<result7.length;i++)
        {
            System.out.println("sum of row "+i+"="+result7[i]);
        }

        System.out.println();
        int[] result8=getColSumOfMatrix(arr);
        for(int i=0;i<result7.length;i++)
        {
            System.out.println("sum of column "+i+"="+result8[i]);
        }

        System.out.println();
        System.out.println("After reversing row");
        getSwapOfRowofMatrix(arr);
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        int[][] a={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println();
        System.out.println("After reversing col");
        getSwapOfColofMatrix(a);
        
    }
    
}
