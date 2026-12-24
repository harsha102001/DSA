
package Leetcodequestion;

public class Testbracketchecker 
{
    public static String isValid(String s) 
    {
        int top=-1;
        char[] arr=s.toCharArray();
        char[] stack=new char[arr.length];

        for(int i=0;i<arr.length;i++)
        {
            if((arr[i]=='(')||(arr[i]=='[')||(arr[i]=='{'))
            {
                top++;
                stack[top]=arr[i];
            }

            else if(((arr[i]==')'&&top<0))||(arr[i]=='}'&&top<0)||(arr[i]==']'&&top<0))
                {
                    return "NO";
                }
            
            else if((arr[i]==')'&&stack[top]=='(')||(arr[i]=='}'&&stack[top]=='{')||(arr[i]==']'&&stack[top]=='['))
            {
                top--;
            }
            else
            {
                return "NO";
            }
        }
        
        if(top==-1)
            {
                return "YES";
            }
            else
            {
                return "NO";
            }
    } 
    public static void main(String[] args) 
    {

        String code = "if(a[i]>0){x++;}";

        System.out.println(isValid(code));
    }
}
