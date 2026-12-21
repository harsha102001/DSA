//circular queue using array
//approach:
//1. one array location is left empty --sacrifice
//because to handle empty and full case

//2.  front points to the empty location before the first element
//3. rear points to last inserted element
//empty condition : front==rear
//full condition :(rear+1)%size
// Because one location is always empty, an array of size N can store oly N-1 elements
// Time Complexity:
//enqueue - O(1)
//dequeue - O(1)
//space :O(n)

package CircularQueue;

public class Circularqueue 
{
    int size;
    int rear;
    int front;
    int[] queue;
    
    // initially front and rear are == 0
    Circularqueue(int size)
    {
        this.size=size;
        this.rear=0;
        this.front=0;
        this.queue=new int[size];
    }

    //check for if quque is full
    //queue becomes full when the next posn of rear becomes equal to front

    public boolean isfull()
    {
        return (rear+1)%size==front;
    }

    //check empty
    //queue becomes empty when front points to rear posn or rear points to front posn
    public boolean isempty()
    {
        return rear==front;
    }

    //enque -insert an element
    //steps:
    //1.check if the queue is full
    //2. move rear one step ahead
    //3. queue[rear]=value

    public void enqueue(int value)
    {
        if(isfull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear=(rear+1)%size;
        queue[rear]=value;
    }

    //dequeue -- delets elements
    //step:
    //1 check for empty
    //2. move front:
    //3. return deleted element

    public int dequeue()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front=(front+1)%size;

        return queue[front];
    }

    //see what at front --front() / peek()
    //returns the front element without removing it.

    public int front()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[(front+1)%size];
    }

    //display

    public void display()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return;
        }

        int i=(front+1)%size;

        do 
        {
            System.out.println(queue[i]+" ");
            i=(i+1)%size;
        }
        while (i!=(rear+1)%size);

        System.out.println();
    }

}
