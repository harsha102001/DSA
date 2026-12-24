package Stack;

public class Mainstack 
{
    public static void main(String[] args)
    {
        Stack stackobj = new Stack(5);

        System.out.println("Is Empty: "+stackobj.isEmpty());

        stackobj.push(10);
        stackobj.push(20);
        stackobj.push(30);
        stackobj.push(40);
        stackobj.push(50);

        stackobj.display();

        System.out.println();

        System.out.println("Top Element: "+stackobj.stacktop());

        System.out.println();

        System.out.println("Element at position 1 : "+stackobj.peek(1));
        System.out.println("Element at position 2 : "+stackobj.peek(2));
        System.out.println("Element at position 3 : "+stackobj.peek(3));
        System.out.println("Element at position 4 : "+stackobj.peek(4));
        System.out.println("Element at position 5 : "+stackobj.peek(5));

        System.out.println();

        System.out.println("Deleted: "+stackobj.pop());
        System.out.println("Deleted: "+stackobj.pop());

        stackobj.display();

        System.out.println();

        System.out.println("Is Empty: "+stackobj.isEmpty());

        System.out.println("Is Full: "+stackobj.isFull());
        
        

    }
    
}
