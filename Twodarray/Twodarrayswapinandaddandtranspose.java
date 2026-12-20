package Twodarray;
public class Twodarrayswapinandaddandtranspose
{

    //Method to do column swap

    public static int[][] columnSwap(int[][] arr)
    {
        //handling null case
        if(arr == null)
        {
            return new int[0][0];
        }

        
        for(int i=0;i<arr.length;i++)
        {
            //handling arr row empty condition
            if(arr[i].length==0)
            {
                return new int[0][0];
            }

            //column swaping logic
            int l=0;
            int r=arr[i].length-1;
            while(l<=r) 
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


    //Method to do row swap 

    public static int[][] rowSwap(int[][] arr)
    {
        //handling null case
        if(arr == null)
        {
            return new int[0][0];
        }
        
        //handling length of row is equal or not
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i].length != arr[0].length)
            {
                return new int[0][0];
            }
        }

        //row swaping logic
        for(int j=0;j<arr[0].length;j++)
        {  
            int l=0;
            int r=arr.length-1;

            while(l<=r)
            {
                int temp=arr[l][j];
                arr[l][j]=arr[r][j];
                arr[r][j]=temp;
                l++;
                r--;
            }
        }

        return arr;
        
    }


    // Addition of two matrix logic

    public static int[][] addTwoRegularMatrix(int[][] arr1,int[][] arr2)
    {
        //handling edge cases

        if (arr1==null|| arr2==null||arr1.length != arr2.length || arr1[0].length != arr2[0].length)
        {
            return new int[0][0];
        }

        //addition logic

        int[][] temp = new int[arr1.length][arr1[0].length];
        for(int i=0;i<arr1.length;i++)
        {
            for(int j=0;j<arr1[i].length;j++)
            {
                temp[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
        return temp;
    }

    //Transpose inplace Method
    
    //Transpose inplace can only able to do for square matrix

    public static int[][] transposeinplace(int[][] arr)
    {
        //handling null condition
        if(arr == null || arr.length == 0)
        {
            return new int[0][0];
        }

        //inplace transpose logic
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr[i].length; j++) {

                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        return arr;
    }



    //Method to print 2d array
 
    public static void display(int[][] arr)
    {
        if(arr==null || arr.length==0)
        {
            System.out.println("Invalid or empty array");
        }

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
        //-------------Addition of 2 matrix---------------

        System.out.println("Addition of 2 Matrix");
        int[][] arr1={{1,2,3},{4,5,6},{7,8,9}};
        int[][] arr2={{1,2,3},{4,5,6},{7,8,9}};

        //int[][] arr1 = {{1},{3, 4}};
        //int[][] arr2 = {{5, 6},{7, 8}};

        //int[][] arr1 = null;
        //int[][] arr2 = {{5, 6},{7, 8}};
        

        int[][] result=addTwoRegularMatrix(arr1, arr2);
        display(result);
        System.out.println();



        //--------------swaping of columns-----------------
        
        System.out.println("Swaping of columns");
        
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        
        //int[][] arr = {{10, 20, 30, 40},{50, 60, 70,80}};
        
        //int[][] arr=null;

        //int[][] arr={{},{}};

        int[][] result1=columnSwap(arr);
        display(result1);
        System.out.println();




        //------------swaping of Rows---------------

        System.out.println("Swaping of rows");

        //int[][] a={{1,2,3},{4,5,6},{7,8,9}};
        
        int[][] a = {{10, 20, 30, 40},{50, 60, 70, 80}};
        
        //int[][] a = {{10, 20},{30, 40},{50, 60},{70, 80}};

        //int[][] a = {{1, 2, 3}};

        //int[][] a = {{10},{20},{30}};
        
        //int[][] a=null;


        int[][] result2=rowSwap(a);
        display(result2);
        System.out.println();


        //------------transpose inplace---------------

        System.out.println("Inplace Transpose");
        int[][] array= {{1, 2, 3},{4, 5, 6},{7, 8, 9}};
        
        //int[][] array={{1}};

        //int[][] array={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        
        //int[][] array=null;
        
        int[][] result3=transposeinplace(array);
        display(result3);
    }
    
}
