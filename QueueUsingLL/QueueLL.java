// Queue implementation using LL
//Insertion -- Rear
// Deletion -- front
// Time Complexity
//Enqueue -- O(1)
//Dequeue--O(1)
//Peek --O(1)
// isempty --O(1)
//display --O(n)

//space complexity : one node uses o(1) space
//therefore total space used is O(n)
package QueueUsingLL;

public class QueueLL 
{
    Node front;
    Node rear;

    QueueLL()
    {
        front=null;
        rear=null;
    }

    //isempty
    public boolean isempty()
    {
        return front==null;
    }

    public void enqueue(int value)
    {
        //creation of newnode
        Node newNode=new Node(value);

        //check if isempty
        if(isempty())
        {
            front=newNode;
            rear=newNode;
        }

        else
        {
            rear.next=newNode;
            rear=newNode;
        }
        System.out.println(value+" Inserted");

    }
    
    public int dequeue()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        else
        {
            int temp=front.data;
            front=front.next;

            //if queue became empty rear should point to null
            if(front==null) // queue is empty
            {
                rear=null; // to establish garbage collection
            }

            return temp;
        }
    }

    public int peek()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        else
        {
            return front.data;
        }
    }

    public void display()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return;
        }
        else
        {
            Node temp=front;

            System.out.print("Front -> ");
            
            while (temp!=null) 
            {
                System.out.print(temp.data);

                if(temp.next!= null)
                {
                    System.out.print("->");
                }
                temp=temp.next;
            }
            System.out.println(" <- rear");
        }

    }
}
