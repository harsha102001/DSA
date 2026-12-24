package Leetcodequestion;

public class Testtrainkthcoaches 
{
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

    // Find K-th coach from the end
    public static int kthFromEnd(Node head, int k) 
    {
        if (head == null || k <= 0) 
        {
            return -1;
        }

        Node temp = head;
        int count = 0;

        while (temp != null) 
        {
            count++;
            temp = temp.next;
        }

        if (k > count) 
        {
            return -1;
        }

        temp = head;
        for (int i = 0; i < count - k; i++) 
        {
            temp = temp.next;
        }

        return temp.data;
    }

    // Create linked list
    public static Node createList(int[] arr) {

        Node head = null;
        Node tail = null;

        for (int value : arr) {

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        return head;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        Node head = createList(arr);

        int k = 2;

        System.out.println(kthFromEnd(head, k));
    }
    
}



//diff type using slow and fast pointer
    // Find K-th coach from the end
    // public static int kthFromEnd(Node head, int k) {

    //     if (head == null || k <= 0) {
    //         return -1;
    //     }

    //     Node fast = head;
    //     Node slow = head;

    //     // Move fast pointer K steps
    //     for (int i = 0; i < k; i++) 
    //     {

    //         if (fast == null) 
    //         {
    //             return -1;
    //         }

    //         fast = fast.next;
    //     }

    //     // Move both pointers
    //     while (fast != null) {

    //         slow = slow.next;
    //         fast = fast.next;
    //     }

    //     return slow.data;
    // }


