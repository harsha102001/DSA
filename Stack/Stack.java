package Stack;

public class Stack 
{
    int size;
    int top;
    int[] stack;
    
    Stack(int size)
    {
        this.size= size; // this andre keyword adu
        top=-1;
        stack=new int[size];
    }

    //isEmpty()

    boolean isEmpty()
    {
        return top==-1;
    }

    //isFull()

    boolean isFull()
    {
        return top == size-1;
    }

    //push()
    void push(int val)
    {
        if(isFull())
        {
            System.out.println("Stack is full");
            return;
        }

        top++;
        stack[top]=val;
    }

    //pop()
    int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int value=stack[top];
        top--;

        return value;
    }

    //stacktop()
    int stacktop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    //peek()
    int peek(int position)
    {
        int index=top-position+1;

        if(index<0 ||index>top)
        {
            System.out.println("Invalid index");
            return -1;
        }
        return stack[index];
    }

    //display()

    void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return;
        }

        System.out.println("\n Stack elements");
        for(int i = top; i >=0; i--)
        {
            System.out.println(stack[i]);
        }

    }



}
