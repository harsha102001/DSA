package Leetcodequestion;

public class Coutoflastword 
{
    public static  int getcount(String s)
    {
        int i =s.length()-1;
        int count=0;
        while(i>=0)
        {
            if(s.charAt(i)==' ' && count==0)
            {
                i--;
            }
            else if(s.charAt(i)==' ' && count!=0)
            {
                break;
            }
            else
            {
                count++;
                i--;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String s="Hello world  ";
        int r=getcount(s);
        System.out.println(r);
    }
    
}
