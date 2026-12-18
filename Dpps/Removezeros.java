public class Removezeros
{
    //brute force approch time complexity is o(n2) for worst case
    public static int[] removezeros(int[] arr)
    {
        if(arr==null ||arr.length==0)
        {
            return new int[]{-1};
        }
        int zerocount=0;
        int index=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                zerocount++;
            }
            else{
                index=i;
                break;
            }
        }

        if(zerocount==arr.length)
        {
            return new int[]{-1};
        }

        else{
            int i=0;
            while (i<zerocount) {
                
                for(int pointer=index;pointer<arr.length;pointer++)
                {
                    arr[pointer-1]=arr[pointer];
                }
                arr[arr.length-1]=0;
                i++;
                index--;
            }
        }
        return arr;
    }

    //After optimization to o(n)

    public static int[] optimizedremovezeros(int[] arr)
    {
        if(arr==null ||arr.length==0)
        {
            return new int[]{-1};
        }

        int writeindex=0;
        for(int readindex=0;readindex<arr.length;readindex++)
        {
            if(arr[readindex]!=0)
            {
                int temp=arr[writeindex];
                arr[writeindex]=arr[readindex];
                arr[readindex]=temp;
                writeindex++;
            }
        }
        return arr;
    }
    public static void main(String[] args) {
        int[] arr={0,0,5,8,20};

        //int[] arr={0,0,0,0,0,0};

        //int[] arr={1,2,3,4};

        //int[] arr={0,0,0,0,0,0,0,0,1};

        int[] result=optimizedremovezeros(arr);
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]+" ");
        }
        
    }

}