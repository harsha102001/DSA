package StackusingLL;

public class Mainstackll 
{

    public static void main(String[] args) 
    {
        StackLL stack=new StackLL();

        System.out.println("------------------");
        System.out.println("Initially");
        System.out.println("------------------");
        
        stack.display();

        System.out.println();
        System.out.println("Is empty: "+stack.isempty());

        System.out.println("------------------");
        System.out.println("Push Ops");
        System.out.println("------------------");

        stack.push(100);

        stack.push(200);

        stack.push(300);

        stack.push(400);

        stack.push(500);

        System.out.println();

        stack.display();

        System.out.println("------------------");
        System.out.println("Peek top element ");
        System.out.println("------------------");

        System.out.println("Top element : "+stack.peek());

        System.out.println("------------------");
        System.out.println("Peek by position element ");
        System.out.println("------------------");

        System.out.println("Position 1 : "+stack.peekposition(1));
        System.out.println("Position 1 : "+stack.peekposition(2));
        System.out.println("Position 1 : "+stack.peekposition(3));
        System.out.println("Position 1 : "+stack.peekposition(4));
        System.out.println("Position 1 : "+stack.peekposition(5));
        System.out.println("Position 1 : "+stack.peekposition(6));

        System.out.println();

        System.out.println("------------------");
        System.out.println("pop ops");
        System.out.println("------------------");

        System.out.println("Popped element : "+stack.pop());
        
        System.out.println();
        stack.display();

        System.out.println("Top after pop");
        System.out.println("Top Element: "+stack.peek());

        System.out.println("------------------");
        System.out.println("pop remaining elements");
        System.out.println("------------------");

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("Is empty: "+stack.isempty());

        System.out.println();

        System.out.println("Try one more pop");

        System.out.println(stack.pop());

        System.out.println();

        System.out.println("Try peek on empty stack ");
        
        System.out.println(stack.peek());

        


        
    }
    
}
