package Twodarray;
public class Twodarray 
{
//Q1 print 2d array

    public static void display(int[][] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr[i].length;j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

//Q2 print 2d array address
    public static void printArrayAddress(int[][] arr)
    {
        System.out.println();
        System.out.println(arr);
    }

    //Q3print row address

    public static void printArrayRowAddress(int[][] arr)
    {
        System.out.println();
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Row "+ i + " Address -----> "+arr[i]);
        }
    }

    //Q4 printrow count

    public static void printArrayRowCount(int[][] arr)
    {
        System.out.println();
        System.out.println("Count of rows: "+ arr.length);
        
    }

    //Q5 print first row

    public static void printArrayfirstRow(int[][] arr)
    {
        System.out.println();
        int i=0;
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[i][j]+" ");
        }
    }

    //Q6 print last row

    public static void printArraylastRow(int[][] arr)
    {
        
        System.out.println("last row of arr is: ");
        int i=arr.length-1;
        for(int j=0;j<arr[0].length;j++)
        {
            System.out.print(arr[i][j]+" ");
        }
    }

    //Q7 print first col

    public static void printArrayfirstcol(int[][] arr)
    {
        System.out.println();
        System.out.println();
        System.out.println("First column is:  ");
        
        int j=0;
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][j]+" ");
        }
    }

    //Q8 print last col

    public static void printArrayLastcol(int[][] arr)
    {
        System.out.println();
        System.out.println();
        System.out.println("Last column is:  ");
        
        int j=arr[0].length-1;
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][j]+" ");
        }
    }

    //Q9 print main diagonal

    public static void printprimaryDiagnolArray(int[][] arr)
    {
        System.out.println();
        System.out.println();
        System.out.println("primary diagnol is:  ");

        int j=0;
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][j]);
            j++;
        }
    }


    //Q9 print secondary diagonal
    public static void printsecondaryDiagnolArray(int[][] arr)
    {
        System.out.println();
        System.out.println();
        System.out.println("Secondary diagnol is:  ");

        int j=arr[0].length-1;
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i][j]);
            j--;
        }
    }




    //Q print column address

    public static void printArrayColumnAddress(int[][] arr)
    {
        System.out.println();
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.print("Row number "+ i +"Column number -->" + j +arr[j]+" ");
                
            }
            System.out.println();
            
        }
    }





    public static void main(String[] args)
    {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        display(arr);

        printArrayAddress(arr);

        printArrayRowAddress(arr);

        printArrayRowCount(arr);

        printArrayfirstRow(arr);

        System.out.println();
        System.out.println();
        printArraylastRow(arr);

        
        printArrayfirstcol(arr);

        printArrayLastcol(arr);

        printprimaryDiagnolArray(arr);

        printsecondaryDiagnolArray(arr);


        //printArrayColumnAddress(arr);
    }
    
}
