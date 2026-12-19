package SortingAndSearchingAlgorithms;
public class Linearsearch 
{

    public void search(int[] num,int key)
    {
        boolean flag=false;
        int index=0;
        for(int i = 0;i<num.length;i++)
        {
            if(num[i]==key)
            {
                flag=true;
                index=i;
                break;
            }
        }

        if(flag)
        {
            System.out.println("Key found at: "+index);
        }
        else
        {
            System.out.println("Key not found");

        }


    }

    public static void main(String[] args)
    {
        int[] arr={10,20,30,40,50};

        Linearsearch myarray=new Linearsearch();

        myarray.search(arr, 50);
    }
    
}
