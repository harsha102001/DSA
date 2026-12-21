package CircularQueue;

public class MainCircularqueue 
{
    public static void main(String[] args) 
    {
        Circularqueue q=new Circularqueue(7);

        System.out.println("Initially");

        q.display();

        System.out.println("\nEnqueu ops");

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.out.println("\n current Queue elements");
        q.display();

        System.out.println("\nFront Element : "+q.front());

        System.out.println("\n Trying to insert 70");
        q.enqueue(70);

        System.out.println("Delete: "+q.dequeue());//10
        System.out.println("Delete: "+q.dequeue());//20

        //current queue - 30 40 50 60

        System.out.println("\n Queue elements after deleting of 10 and 20 ");
        q.display();

        System.out.println("Front element Now: "+q.front());

        System.out.println("\nTrying to insert 70 and 80");

        q.enqueue(70);
        q.enqueue(80);

        System.out.println("Now the queue elemnts are ");
        q.display();

        System.out.println("Now front elements was: "+ q.front());//30
        
    }
    
}
