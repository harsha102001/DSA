package Queueusingarray;

public class Mainqueue 
{
    public static void main(String[] args) 
    {
        Queue queue = new Queue(5);

        boolean result=queue.isempty();
        System.out.println(result);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        queue.display();

        int deque1value=queue.dequeue();
        System.out.println(deque1value);

    }
    
    
}
