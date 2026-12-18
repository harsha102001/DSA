package Queueusingarray;

public class Queue 
{
    int size;
    int[] queue;
    int front;
    int rear;

    Queue(int size)
    {
        this.size=size;

        this.queue = new int[size];

        this.front=-1;

        this.rear=-1;
    }


    //isempty
    public boolean isempty()
    {
        return front==rear;
    }

    //isfull
    public boolean isfull()
    {
        return rear==size-1;
    }

    //enqueue
    public void enqueue(int value)
    {
        if(isfull())
        {
            System.out.println("Queue is full");
            return;
        }
        else
        {
            rear++;
            queue[rear]=value;
        }
    }

    //dequeue
    public int dequeue()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1 ;
        }
        if(front==-1)
        {
            front++;
        }
        
        int value = queue[front];
        front++;
        return value;
    }

    //first element

    public int first()
    {
        if(isempty())
        {
            System.out.println("Queue empty");
        }
        return queue[front];
    }

    //last element
    public int last()
    {
        if(isempty())
        {
            System.out.println("Queue empty");
        }
        return queue[rear];
    }

    //display
    public void display()
    {
        if(isempty())
        {
            System.out.println("Nothing to display");
            return;
        }

        System.out.println("Front");

        for(int i=front+1;i<=rear;i++)
        {
            System.out.println(queue[i]);
            System.out.println("-----------");
        }
        System.out.println("Rear");
    }

}
