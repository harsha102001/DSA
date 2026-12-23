package Leetcodequestion;

public class TestUniquechar 
{
    public static String isUnique(String s)
    {
        String str=s.toLowerCase();
        int[] frequency = new int[26];
        
        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z') 
            {
                frequency[ch - 'a']++;
            }
        }

        // Find first character occurring once
        for (int i = 0; i < str.length(); i++) 
        {
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z' && frequency[ch - 'a'] == 1) 
            {
                return String.valueOf(ch);
            }
        }

        return "-1"; // Return -1 if no unique character is found

    }

    public static void main(String[] args) 
    {
        String s="aabb";
        String r=isUnique(s);
        System.out.println(r);
    }
}
