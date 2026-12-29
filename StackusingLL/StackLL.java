package StackusingLL;

public class StackLL 
{
    Node top;

    StackLL()
    {
        top=null;
    }

    //isempty

    public boolean isempty()
    {
        return top==null;

    }

    //push
    public void push(int value)
    {
        Node newnode=new Node(value);

        newnode.next=top;

        top=newnode;

        System.out.println(value + "pushed");
    }

    //pop
    public int pop()
    {
        if(isempty())
        {
            System.out.println("Stack is empty");
            return -1;
        }
        int value=top.data;

        top=top.next;

        return value;
    }

    //peek
    public int peek()
    {
        if(isempty())
        {
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    //peek at position

    public int peekposition(int position)
    {
        if(position<1)
        {
            System.out.println("Invalid Position");
            return -1;
        }

        Node temp=top;
        int count=1;
        while(temp!=null && count<position)
        {
            temp=temp.next;
            count++;
        }

        if(temp==null)
        {
            System.out.println("Position does not exist");
            return -1;
        }

        return temp.data;

    }

    //display()
    public void display()
    {
        if(isempty())
        {
            System.out.println("stack is empty");
            return;
        }

        System.out.println("Top");

        Node temp = top;
        while(temp!=null)
        {
            System.out.println("| "+temp.data +" |");
            System.out.println("-------------");

            temp=temp.next;
        }
    }
}
