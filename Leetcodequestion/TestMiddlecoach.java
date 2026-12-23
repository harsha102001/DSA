package Leetcodequestion;
public class TestMiddlecoach
{

// static int middleCoach(Node head) {

//     if (head == null) {
//         return -1;
//     }

//     Node slow = head;
//     Node fast = head;

//     while (fast != null && fast.next != null) {
//         slow = slow.next;
//         fast = fast.next.next;
//     }

//     return slow.data;
// }



    static class Node 
    {
        int data;
        Node next;

        Node(int data) 
        {
            this.data = data;
            this.next = null;
        }
    }

    static int middleCoach(Node head) 
    {

        if (head == null) 
        {
            return -1;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    public static void main(String[] args) {

        
        Node head = null;
        Node tail = null;

        for (int i = 1; i <= 5; i++) 
        {
            Node newNode = new Node(i);
            if (head == null) 
            {
                head = newNode;
                tail = newNode;
            } 
            else 
            {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.println(middleCoach(head));
    }
}

