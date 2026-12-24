package Leetcodequestion;

public class Testpasswordchecker 
{
    // Process password with backspace
    public static String checkpassword(String s1, String s2) 
    {
        char[] stack1 = new char[s1.length()];
        char[] stack2 = new char[s2.length()];
        int top1 = -1, top2 = -1;

        for (int i = 0; i < s1.length(); i++) 
        {
            char ch = s1.charAt(i);
            if (ch == '#') 
            {
                if (top1 >= 0) 
                {
                    top1--;
                }
            } 
            else 
            {
                top1++;
                stack1[top1] = ch;
            }
        }

        for (int i = 0; i < s2.length(); i++) 
        {
            char ch = s2.charAt(i);
            if (ch == '#') 
            {
                if (top2 >= 0) 
                {
                    top2--;
                }
            } 
            else 
            {
                top2++;
                stack2[top2] = ch;
            }
        }

        if (top1 != top2) 
        {
            return "NO";
        }
        
        for (int i = 0; i <= top2; i++) 
        {
            if (stack1[i] != stack2[i]) 
            {
                return "NO";
            }
        }
        return "YES";
    }

    public static void main(String[] args) {

        String s1 = "ab#c";
        String s2 = "ad#c";

        System.out.println(checkpassword(s1, s2));
    }
    
}
