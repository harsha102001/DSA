package Singlylinkedlist;

public class Singlylinkedlistoperations 
{

    private Node head;
    private  int count;

    public Singlylinkedlistoperations()
    {
        this.head = null;
        this.count = 0;
    }
    
    //insert at start function
    void insertAtStart(int data)
    {
        Node newnode = new Node(data);

        if(this.head == null)
        {
            this.head = newnode;
        }

        else
        {
            newnode.next = this.head;
            this.head = newnode;
        }
        this.count++;
        return;

    }

    //insert at end function
    void insertAtEnd(int data)
    {
        Node newnode = new Node(data);

        if(head == null)
        {
            this.head = newnode;

            
        }
        else
        {
            Node temp = this.head;

            while (temp.next!= null) 
            {
                temp = temp.next;
            }

            temp.next = newnode;
        }
        this.count++;
        return;
        
    }

    void insertAtEnd(Node newnode)
    {

        if(head == null)
        {
            this.head = newnode;
            
        }
        else
        {
            Node temp = this.head;

            while (temp.next!= null) 
            {
                temp = temp.next;
            }

            temp.next = newnode;
        }
        this.count++;
        return;
        
    }

    //insert at certain position
    void insertAtCertainPosition(int data,int position)
    {
        
        if(position>this.count || position<1)
        {
            System.out.println("invalid position");
            System.out.println();
            return;
        }

        if(position == 1)
        {
            this.insertAtStart(data);
            return;
        }

        
        Node newnode = new Node(data);
        Node temp = this.head;
        int count=1;

        while (count < position-1) 
        {
            temp=temp.next;
            count++;
        }

        newnode.next=temp.next;
        temp.next=newnode;
        
        this.count++;
        return;

    }

    //Search element
    boolean searchkey(int key)
    {
        boolean flag=false;
        if(this.head==null)
        {
            System.out.println("List is empty");
        }

        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==key)
            {
                flag=true;
                break;
            }
            temp=temp.next;
        }
        return flag;
    }

    // Delete at start
    void deleteAtStart()
    {
        if(this.head==null)
        {
            System.out.println("List is empty");
            return;
        }

        this.head=this.head.next;
        this.count--;
        return;

    }

    // Delete at end
    void deleteAtEnd()
    {
        if(this.head==null)
        {
            System.out.println("List is empty");
            return;
        }

        Node temp=this.head;
        int count=1;
        while(count<this.count-1)
        {
            temp=temp.next;
            count++;
        }
        temp.next=null;
        this.count--;
        return;

    }

    //delete at certain position
    void deleteAtCertainPosition(int position)
    {
        if(this.head==null)
        {
            System.out.println("List is empty");
            return;
        }

        if(position>this.count || position<1)
        {
            System.out.println("invalid position");
            System.out.println();
            return;
        }

        if(position==1)
        {
            this.deleteAtStart();
            return;
        }

        Node temp=this.head;
        int count=1;
        while(count<position-1)
        {
            temp=temp.next;
            count++;
        }
        temp.next=temp.next.next;
        this.count--;
        return;

    }

    //create loop

    void createloop()
    {
        if(this.head==null)
        {
            return;
        }

        Node temp=this.head;
        while (temp.next!=null) 
        {
            temp=temp.next;
        }
        temp.next=this.head;

    }

    //141 leetcode problem find loop

    void hasCycle()
    {
        Node slow=head;
        Node fast=head;
        boolean flag=false;
        while(fast !=null && fast.next!=null)
        {
            fast=fast.next.next;
            slow=slow.next;

            if(slow==fast)
            {
                flag=true;
                break;
            }
        }
    
        if(flag)
        {
            System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
    }

    void findmid()
    {
        if(this.head==null)
        {
            System.out.println("List is empty");
        }

        if(this.head.next==null)
        {
            System.out.println(this.head.data);
        }

        Node slow=head;
        Node fast=head;

        while(fast.next !=null && fast.next.next!=null)
        {
            fast=fast.next.next;
            slow=slow.next;
        }
        if(this.count%2==0)
        {
            System.out.println(slow.next.data);
        }
        else
        {
            System.out.println(slow.data);
        }
        return;

    }


    // two list joining them for 1st list buy sorting input is 2 sorted list
    void join2ll(Singlylinkedlistoperations l1,Singlylinkedlistoperations l2)
    {
        Node walkerOfSll1=l1.head;

        if(l1.head==null && l2.head==null)
        {
            return;
        }

        if(l1.head==null && l2.head!=null)
        {
            l1.head=l2.head;
            l1.count=l2.count;
            return;
        }

        if(l2.head==null && l1.head!=null)
        {
            return;
        }
        
        while(l2.head!=null && walkerOfSll1.data>l2.head.data)
        {
            Node walkerOfSll2=l2.head;
            l2.head=l2.head.next;
            walkerOfSll2.next=l1.head;
            l1.head=walkerOfSll2;
            l1.count++;
            l2.count--;
            walkerOfSll1=l1.head; 
        }


        while(walkerOfSll1.next!=null && l2.head!=null)
        {
            if(walkerOfSll1.data==l2.head.data)
            {
                l2.head=l2.head.next;
                l2.count--;
            }

            Node walkerOfSll2=l2.head;
            while(walkerOfSll1.data<walkerOfSll2.data && walkerOfSll1.next.data>walkerOfSll2.data)
            {
                
                l2.head =walkerOfSll2.next;
                walkerOfSll2.next=walkerOfSll1.next;
                walkerOfSll1.next=walkerOfSll2;
                l1.count++;
                l2.count--;

            } 
            walkerOfSll1=walkerOfSll1.next;
        }

        while(walkerOfSll1.next==null && l2.head!=null &&walkerOfSll1.data!=l2.head.data)
        {
            walkerOfSll1.next=l2.head;
            l1.count+=l2.count;
        }
        l2.head=null;
        l2.count=0;
        return ;
    }

    
    Node getNodeAtStartAndRemoveIt()
    {
        if(this.head == null)
        {
            System.out.println("List is empty");
            return null;
        }

        Node firstNode = this.head;

        this.head = this.head.next;

        firstNode.next = null;  // IMPORTANT: disconnect the extracted node

        this.count--;

        return firstNode;
    }


public static Singlylinkedlistoperations mergerLists(Singlylinkedlistoperations firstList, Singlylinkedlistoperations secondList)
{
    Singlylinkedlistoperations mergedList = new Singlylinkedlistoperations();

    if(firstList == null)
    {
        return secondList;
    }

    if(secondList == null)
    {
        return firstList;
    }

    while(firstList.head != null && secondList.head != null)
    {
        Node firstNode = null;

        if(firstList.head.data < secondList.head.data)
        {
            firstNode = firstList.getNodeAtStartAndRemoveIt();
        }
        else
        {
            firstNode = secondList.getNodeAtStartAndRemoveIt();
        }

        mergedList.insertAtEnd(firstNode);
    }

    Singlylinkedlistoperations unfinishedList = null;

    if(firstList.head != null)
    {
        unfinishedList = firstList;
    }
    else if(secondList.head != null)
    {
        unfinishedList = secondList;
    }

    if(unfinishedList != null)
    {
        while(unfinishedList.head != null)
        {
            Node newNode = unfinishedList.getNodeAtStartAndRemoveIt();
            mergedList.insertAtEnd(newNode);
        }
    }

    System.out.println("Merged List: ");

    return mergedList;
}



    //Display function
    void printAllNodes()
    {
        if(this.count == 0)
        {
            System.out.println("List is empty");
            System.out.println();
            return;
        }

        else
        {
            Node temp = this.head;
            System.out.println("in SLL we have "+this.count+" Nodes");
            while (temp!= null) 
            {
                System.out.print(temp.data + "--> ");
                temp=temp.next;
            }
            System.out.println("null");
            System.out.println();

        }
        return;
    }


    //display skip
    void printAllNodesSkip()
    {
        if(this.count == 0)
        {
            System.out.println("List is empty");
            System.out.println();
            return;
        }

        else
        {
            Node temp = this.head;
            System.out.println("in SLL we have "+this.count+" Nodes But we are skiping even node");
            
            while (temp!= null) 
            {
                System.out.print(temp.data + "--> ");

                if(temp.next==null)
                {
                    break;
                }
                temp=temp.next.next;
                
            }
            //System.out.println("null");
            System.out.println();
            System.out.println();

        }
        return;
    }
    
}
