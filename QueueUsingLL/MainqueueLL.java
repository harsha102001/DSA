package QueueUsingLL;

public class MainqueueLL
{
    public static void main(String[] args) 
    {
        QueueLL q=new QueueLL();
        
        q.display();

        System.out.println("Is empty: "+q.isempty());

        System.out.println();

        System.out.println("-----------");
        System.out.println("Enqueue");
        System.out.println("-----------");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        System.out.println();

        q.display();

        System.out.println();

        System.out.println("Front element : "+q.peek());

        System.out.println("-----------");
        System.out.println("Dequeue");
        System.out.println("-----------");

        System.out.println(q.dequeue());

        System.out.println();

        q.display();

        System.out.println();

        System.out.println("---------------------");

        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());

        System.out.println();

        q.display();

        System.out.println("Is empty: "+q.isempty());

        System.out.println();

        System.out.println("Try one more dequeue");

        System.out.println(q.dequeue());

        System.out.println();

        System.out.println("Try Peek");

        System.out.println( q.peek());

    }
}