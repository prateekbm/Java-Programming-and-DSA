
public class SinglyLinkedLIst
{
    private Node head;
    private int count;

    // Constructor
    public SinglyLinkedLIst()
    {
        this.head = null;
        this.count = 0;
    }

    // Node class
    static class Node
    {
        int data;
        Node next;

        Node(int data)
        {
            this.data = data;
            next = null;
        }
    }
    
    
    // Insert at Start
    void insertAtStart(int data)
    {
        Node newNode = new Node(data);

        if(this.head == null)
        {
            this.head = newNode;
        }
        else
        {
            newNode.next = this.head;
            this.head = newNode;
        }

        this.count++;
    }

    // Insert at End
    void insertAtEnd(int data)
    {
        Node newNode = new Node(data);

        if(this.head == null)
        {
            this.head = newNode;
        }
        else
        {
            Node currentNode = this.head;

            while(currentNode.next != null)
            {
                currentNode = currentNode.next;
            }

            currentNode.next = newNode;
        }

        this.count++;
    }

    // Insert at Any Position
    void insertAtAnyPosition(int data, int position)
    {
        if(position < 1 || position > this.count + 1)
        {
            System.out.println("Invalid Position");
            return;
        }

        if(position == 1)
        {
            this.insertAtStart(data);
            return;
        }

        if(position == this.count + 1)
        {
            this.insertAtEnd(data);
            return;
        }

        Node currentNode = this.head;
        Node newNode = new Node(data);

        for(int i = 1; i < position - 1; i++)
        {
            currentNode = currentNode.next;
        }

        newNode.next = currentNode.next;
        currentNode.next = newNode;

        this.count++;
    }

    // Search Node
    public void searchNode(int key)
    {
        if(this.head == null)
        {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = this.head;

        while(currentNode != null)
        {
            if(currentNode.data == key)
            {
                System.out.println("Element found: " + key);

                break;
            }

            currentNode = currentNode.next;
        }

        System.out.println("Element not found");
    }

    // Print All Nodes
    public void printAllNodes()
    {
        System.out.print("Head ---> ");

        if(this.head == null)
        {
            System.out.println("NULL");
            return;
        }

        Node currentNode = this.head;

        while(currentNode != null)
        {
            System.out.print(currentNode.data + " ---> ");
            currentNode = currentNode.next;
        }

        System.out.println("NULL");
    }


    void deleteAtStart()
    {
        if(this.head == null)
        {
            return;
        }
        this.head= this.head.next;
        this.count--;
    }

    void deleteAtEnd()
    {
        if(this.head == null)
        {
            return;
        }

        if(this.head.next == null)
        {
            this.head = null;
            return;
        }

        Node walker = this.head;
        while(walker.next.next != null)
        {
            walker = walker.next;
        }

        walker.next = null;
        this.count--;

    }

    void deletATAnyPosition(int position)
    {
        if(position < 1 || position > this.count)
        {
            System.out.println("Invalid Position");
            return;
        }
    
        if(position == 1)
        {
            this.deleteAtStart();
            return;
        }
    
        if(position == this.count)
        {
            this.deleteAtEnd();
            return;
        }
    
        Node walker = this.head;
    
        for(int i = 1; i < position - 1; i++)
        {
            walker = walker.next;
        }
    
        walker.next = walker.next.next;
    
        this.count--;
    }
    // Skip Alternate Nodes
    public void skippNodes()
    {
        System.out.print("Head ---> ");

        if(this.head == null)
        {
            System.out.println("NULL");
            return;
        }

        Node currentNode = this.head;

        while(currentNode != null)
        {
            System.out.print(currentNode.data + " ---> ");

            if(currentNode.next != null)
            {
                currentNode = currentNode.next.next;
            }
            else
            {
                break;
            }
        }

        System.out.println("NULL");
    }


    boolean hasLoopInSll()
    {
        if(this.head == null)
        {
            System.out.println("SLL is empty");
            return false;
        }
    
        Node slow = this.head;
        Node fast = this.head;
    
        while(slow != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
    
            if(slow == fast)
            {
                System.out.println("Yes SLL has loop");
                return true;
            }
        }
    
        System.out.println("SLL has no loop");
        return false;
    }


    void findMiddle()
    {
        if(this.head == null)
        {
            System.out.println("SLL is empty");
            return;
        }
    
        Node slow = this.head;
        Node fast = this.head;
    
        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
    
        System.out.println("Middle element: " + slow.data);
    }

    void createLoop()
    {
        if(this.head == null)
        {
            System.out.println("SLL is empty");
            return;
        }
    
        Node walker = this.head;
    
        while(walker.next != null)
        {
            walker = walker.next;
        }
    
        walker.next = this.head.next;
    
        System.out.println("Loop created");
    }
    // Main Method
    public static void main(String[] args)
    {
        SinglyLinkedLIst singlylist = new SinglyLinkedLIst();
        SinglyLinkedLIst luckyNumbers = new SinglyLinkedLIst();

        // Initially Empty
        singlylist.printAllNodes();
         singlylist.deleteAtStart();
         singlylist.deleteAtEnd();
        singlylist.printAllNodes();
         System.out.println();
        singlylist.findMiddle();

        // Insert at Start
        singlylist.insertAtStart(100);
        singlylist.printAllNodes();

         System.out.println();
        singlylist.findMiddle();
        //  singlylist.deleteAtStart();
         singlylist.deletATAnyPosition(1);
        singlylist.printAllNodes();
         luckyNumbers.printAllNodes();
        luckyNumbers.insertAtStart(29);
        singlylist.deleteAtEnd();
        singlylist.printAllNodes();
        luckyNumbers.printAllNodes();

        singlylist.insertAtStart(200);
        luckyNumbers.insertAtStart(999);
        luckyNumbers.printAllNodes();

        singlylist.insertAtStart(300);
        singlylist.printAllNodes();

        luckyNumbers.insertAtStart(119);
        luckyNumbers.printAllNodes();

        // Insert at End
        singlylist.insertAtEnd(400);
        singlylist.printAllNodes();

        // Insert at Any Position
        singlylist.insertAtAnyPosition(500, 3);
        singlylist.printAllNodes();

        singlylist.insertAtAnyPosition(11111, 1);
        singlylist.printAllNodes();

        singlylist.insertAtAnyPosition(2222, 7);
        singlylist.printAllNodes();System.err.println();
        System.out.println();
        singlylist.findMiddle();

        singlylist.insertAtAnyPosition(44444, 22);
        singlylist.printAllNodes();



        singlylist.insertAtAnyPosition(0, 2);
        singlylist.printAllNodes();

        singlylist.insertAtAnyPosition(1010, 6);
        singlylist.printAllNodes();

        // Search Node
        System.out.println("\nSearching...");
        singlylist.searchNode(500);
        singlylist.searchNode(9999);

        // Skip Alternate Nodes
        // System.out.println("\nSkipping Alternate Nodes:");
        // singlylist.skippNodes();

        // System.out.println("Skipping Alternate Nodes:");

        // singlylist.skippNodes();
        
        // System.out.println("Program Completed");

        System.out.println();
        


        singlylist.deleteAtStart();
        singlylist.printAllNodes();

        singlylist.deleteAtEnd();
        singlylist.printAllNodes();

        singlylist.printAllNodes();

        singlylist.deletATAnyPosition(3);
        singlylist.printAllNodes();
        
        singlylist.deletATAnyPosition(10);
        singlylist.printAllNodes();

        singlylist.deletATAnyPosition(0);
        singlylist.printAllNodes();


        System.err.println("");
        System.err.println("");
        
       
    SinglyLinkedLIst luckyNumber = new SinglyLinkedLIst();
    
        // Insert elements
        luckyNumber.insertAtEnd(10);

        luckyNumber.hasLoopInSll();
        System.out.println();


        luckyNumber.createLoop();
        luckyNumber.hasLoopInSll();
        System.out.println();
        luckyNumber.insertAtStart(20);
        luckyNumber.insertAtEnd(30);
        luckyNumber.insertAtEnd(40);
         luckyNumber.findMiddle();
         System.out.println();
        
        luckyNumber.insertAtEnd(50);
    
        // Display before deletion
        luckyNumber.printAllNodes();
        luckyNumber.findMiddle();

        System.out.println();
        System.out.println();
    
        // Delete elements
        luckyNumber.deleteAtStart();
        luckyNumber.deleteAtEnd();
    
        // Display after deletion
     luckyNumber.printAllNodes();
    
        // Create loop
        luckyNumber.createLoop();
    
        // Check loop
        luckyNumber.hasLoopInSll();
    }








    }

