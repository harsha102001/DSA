/*Given the scores of three players across matches, return which player (1, 2 or 3) has the highest
total.
Input to the function:  [30, 45, 20], [50, 10, 40] and [25, 35, 30]
Return from the function:  2*/
package ArrayDpp;

public class Highesttotal {

    public static int gethighestscore(int[] score1,int[] score2,int[] score3)
    {

        if(score1==null || score1.length==0 || score2==null ||score2.length==0 || score3==null ||score3.length==0 )
        {
            return -1;
        }

        int total1=0;
        int total2=0;
        int total3=0;

        if(score1.length==score2.length && score1.length==score3.length)
        {
            for(int i=0;i<score1.length;i++)
            {
                total1=total1+score1[i];
                total2=total2+score2[i];
                total3=total3+score3[i];
            }
        }

        else
        {
            for(int i=0;i<score1.length;i++)
            {
                total1=total1+score1[i];
            }

            for(int i=0;i<score2.length;i++)
            {
                total2=total2+score2[i];
            }

            for(int i=0;i<score3.length;i++)
            {
                total3=total3+score3[i];
            }

        }

        if(total1>total2 && total1>total3)
            {
                return 1;
            }
            else if(total2>total1 && total2>total3)
            {
                return 2;
            }
            else
            {
                return 3;
            }

    }

    public static void main(String[] args)
    {
        int[] a={30, 45, 20};
        int[] b={50, 10, 40};
        int[] c={25, 35, 30};

        int result=gethighestscore(a, b, c);
        System.out.println(result);
    }
    
}
