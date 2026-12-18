import java.util.*;
public class Dpps 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age: ");

        int age=sc.nextInt();

        System.out.println("Enter 1 for Indian Nationality \n Enter 2 for other: ");
        int Nationality=sc.nextInt();

        if(age>=18 && Nationality==1)
        {
            System.out.println("Your are elligible to Vote");
        }
        else
        {
            System.out.println("Your not elligible to vote");
        }

        sc.close();
    }
    
}
