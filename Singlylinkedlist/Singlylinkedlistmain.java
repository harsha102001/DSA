package Singlylinkedlist;

public class Singlylinkedlistmain 
{
    public static void main(String[] args)
    {
        // Singlylinkedlistoperations obj = new Singlylinkedlistoperations();

        // obj.printAllNodes();

        // obj.insertAtStart(100);

        // obj.printAllNodes();

        // obj.insertAtEnd(200);

        // obj.printAllNodes();

        // obj.insertAtCertainPosition(150,2);

        // obj.printAllNodes();

        // obj.insertAtCertainPosition(250, 1);

        // obj.printAllNodes();

        // obj.printAllNodesSkip();

        // obj.insertAtEnd(300);

        // obj.printAllNodes();

        // obj.printAllNodesSkip();

        // obj.printAllNodes();

        // obj.deleteAtStart();

        // obj.printAllNodes();

        // obj.deleteAtEnd();

        // obj.printAllNodes();

        // boolean result=obj.searchkey(150);
        
        // System.out.println(result);
        // System.out.println();

        // obj.deleteAtCertainPosition(1);

        // obj.printAllNodes();

        //obj.hasCycle();

        //obj.createloop();

        //obj.hasCycle();

        // obj.findmid();

        







        Singlylinkedlistoperations sll1 = new Singlylinkedlistoperations();
        Singlylinkedlistoperations sll2 = new Singlylinkedlistoperations();

        //test case 1 

        sll1.insertAtEnd(10);
        sll1.insertAtEnd(20);
        sll1.insertAtEnd(30);
        

        sll1.printAllNodes();

        sll2.insertAtEnd(4);
        sll2.insertAtEnd(50);
        sll2.insertAtEnd(60);
        sll2.printAllNodes();

        // sll1.join2ll(sll1, sll2);
        // sll1.printAllNodes();
        // sll2.printAllNodes();

        Singlylinkedlistoperations mergedlist=Singlylinkedlistoperations.mergerLists(sll1, sll2);
        mergedlist.printAllNodes();
        

        //test case 2  diffrence length


        // sll1.insertAtEnd(5);
        // sll1.insertAtEnd(10);
        // sll1.insertAtEnd(20);
        

        // sll1.printAllNodes();

        // sll2.insertAtEnd(1);
        // sll2.insertAtEnd(2);
        // sll2.insertAtEnd(3);
        // sll2.insertAtEnd(4);
        // sll2.insertAtEnd(6);
        // sll2.insertAtEnd(7);
        
        // sll2.printAllNodes();

        // sll1.join2ll(sll1, sll2);
        // sll1.printAllNodes();


        //test case 3  first sll empty
    
        // sll1.printAllNodes();

        // sll2.insertAtEnd(10);
        // sll2.insertAtEnd(20);
        // sll2.insertAtEnd(30);
        
        // sll2.printAllNodes();

        //test case 4 Second sll empty

        // sll1.insertAtEnd(10);
        // sll1.insertAtEnd(20);
        // sll1.insertAtEnd(30);
        // sll1.printAllNodes();

        // sll2.printAllNodes();

        // sll1.join2ll(sll1, sll2);
        // sll1.printAllNodes();

        
        //test case 5 duplicate elements
        // sll1.insertAtEnd(10);
        // sll1.insertAtEnd(20);
        // sll1.insertAtEnd(30);
        // sll1.printAllNodes();

        // sll2.insertAtEnd(10);
        // sll2.insertAtEnd(15);
        // sll2.insertAtEnd(30);
        // sll2.printAllNodes();
        
        // sll1.join2ll(sll1, sll2);
        // sll1.printAllNodes();       

        
        // sll1.join2ll(sll1, sll2);
        // sll1.printAllNodes();

    }
    
}
