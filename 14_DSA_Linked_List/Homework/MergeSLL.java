
public class MergeSLL
{
    private Node head;
    private int count;

    public MergeSLL()
    {
        this.head = null;
        this.count = 0;
    }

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

    void inserAtEnd(int data)
    {
        Node newNode = new Node(data);

        if(this.head == null)
        {
            this.head = newNode;
        }
        else
        {
            Node walker = this.head;

            while(walker.next != null)
            {
                walker = walker.next;
            }

            walker.next = newNode;
        }

        this.count++;
    }

    void inserAtEnd(Node newNode)
    {
        if(this.head == null)
        {
            this.head = newNode;
        }
        else
        {
            Node walker = this.head;

            while(walker.next != null)
            {
                walker = walker.next;
            }

            walker.next = newNode;
        }

        this.count++;
    }

    void printNodes()
    {
        System.out.print("Head --> ");

        Node walker = this.head;

        while(walker != null)
        {
            System.out.print(walker.data + " --> ");
            walker = walker.next;
        }

        System.out.print("null");
    }

    Node getNodeAtStartAndRemovaIt()
    {
        if(this.head == null)
        {
            return null;
        }

        Node firstNode = this.head;

        this.head = this.head.next;

        this.count--;

        firstNode.next = null;

        return firstNode;
    }

    MergeSLL mergeSortedLists(MergeSLL firstList, MergeSLL secondList)
    {
        if(firstList == null && secondList == null)
        {
            return null;
        }

        if(firstList == null)
        {
            return secondList;
        }

        if(secondList == null)
        {
            return firstList;
        }

        Node first = firstList.head;
        Node second = secondList.head;

        MergeSLL mergedList = new MergeSLL();

        while(first != null && second != null)
        {
            Node selectedNode;

            if(first.data < second.data)
            {
                selectedNode = first;
                first = first.next;
            }
            else
            {
                selectedNode = second;
                second = second.next;
            }

            selectedNode.next = null;

            mergedList.inserAtEnd(selectedNode);
        }

        while(first != null)
        {
            Node nextNode = first.next;
            first.next = null;
            mergedList.inserAtEnd(first);
            first = nextNode;
        }

        while(second != null)
        {
            Node nextNode = second.next;
            second.next = null;
            mergedList.inserAtEnd(second);
            second = nextNode;
        }

        return mergedList;
    }

    
public static void main(String[] args)
    {
       
        System.out.println("\nTEST CASE 1: Both Lists Empty");
    
        MergeSLL listOne = new MergeSLL();
        MergeSLL listTwo = new MergeSLL();
    
        MergeSLL mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 2: First List Empty");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listTwo.inserAtEnd(10);
        listTwo.inserAtEnd(20);
        listTwo.inserAtEnd(30);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 3: Second List Empty");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listOne.inserAtEnd(20);
        listOne.inserAtEnd(30);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 4: Both Lists Have One Node");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listTwo.inserAtEnd(20);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
      
        System.out.println("\nTEST CASE 5: First List Has Smaller Values");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listOne.inserAtEnd(20);
        listOne.inserAtEnd(30);
    
        listTwo.inserAtEnd(40);
        listTwo.inserAtEnd(50);
        listTwo.inserAtEnd(60);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 6: Second List Has Smaller Values");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(40);
        listOne.inserAtEnd(50);
        listOne.inserAtEnd(60);
    
        listTwo.inserAtEnd(10);
        listTwo.inserAtEnd(20);
        listTwo.inserAtEnd(30);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 7: Different Number Of Nodes");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listOne.inserAtEnd(20);
        listOne.inserAtEnd(30);
    
        listTwo.inserAtEnd(5);
        listTwo.inserAtEnd(15);
        listTwo.inserAtEnd(25);
        listTwo.inserAtEnd(35);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 8: Duplicate Values");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listOne.inserAtEnd(20);
        listOne.inserAtEnd(30);
    
        listTwo.inserAtEnd(10);
        listTwo.inserAtEnd(20);
        listTwo.inserAtEnd(30);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 9: Negative Values");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(-10);
        listOne.inserAtEnd(0);
        listOne.inserAtEnd(10);
    
        listTwo.inserAtEnd(-20);
        listTwo.inserAtEnd(5);
        listTwo.inserAtEnd(15);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 10: One Node In First List");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(15);
    
        listTwo.inserAtEnd(10);
        listTwo.inserAtEnd(20);
        listTwo.inserAtEnd(30);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
        
        System.out.println("\nTEST CASE 11: One Node In Second List");
    
        listOne = new MergeSLL();
        listTwo = new MergeSLL();
    
        listOne.inserAtEnd(10);
        listOne.inserAtEnd(20);
        listOne.inserAtEnd(30);
    
        listTwo.inserAtEnd(15);
    
        mergedList = listOne.mergeSortedLists(listOne, listTwo);
    
        mergedList.printNodes();
        System.out.println();
    
    
       
        
    }
    
}
