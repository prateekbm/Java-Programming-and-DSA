public class HomeworkSLL 
{
    private Node head;
    private int count;

    public HomeworkSLL()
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
            next = null;
        }

    }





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

    void insertAtEnd(int data)
    {
        Node newNode = new Node(data);
        if(this.head == null)
        {
            this.head = newNode;
            return;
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

    void insertAtAnyPosition(int data, int position)
    {
        if(position < 1 || position > this.count+1)
        {
            System.out.println("Invalid position");
            return;
        }

        if(position == 1)
        {
            insertAtStart(data);
            return;
        }

        if(position == this.count+1)
        {
            insertAtEnd(data);
            return;
        }

        Node newNode = new Node(data);

        Node currentNode = this.head;

        for(int i = 1; i < position -1; i++)
        {
            currentNode = currentNode.next;
            
        }
        newNode.next = currentNode.next;
        currentNode.next = newNode;



    }

    public void printAllNodes()
    {
        System.out.print("HEAD ---> ");
        if(this.head == null)
        {
            System.out.println("SLL is NUll");
            return;
        }
        else
        {
            Node walker = this.head;
            while(walker!=null)
            {
                System.out.print(walker.data + " ---> ");
                walker = walker.next;
            }

            System.out.println("NULL");
        }
    }


    




    public static void main(String[] args) 
    {
        HomeworkSLL singlyList = new HomeworkSLL();
        
        singlyList.printAllNodes();
        
        singlyList.insertAtStart(100);
        singlyList.printAllNodes();
        singlyList.insertAtStart(200);
        singlyList.printAllNodes();
        singlyList.insertAtStart(300);
        singlyList.printAllNodes();
        singlyList.insertAtEnd(400);
        singlyList.printAllNodes();
        singlyList.insertAtEnd(600);
        singlyList.printAllNodes();
        singlyList.insertAtAnyPosition(500, 5);
        singlyList.printAllNodes();
        singlyList.insertAtAnyPosition(50, 1);
        singlyList.printAllNodes();
        singlyList.insertAtAnyPosition(5000, 7);
        singlyList.printAllNodes();
        singlyList.insertAtAnyPosition(500, 12);
        singlyList.printAllNodes();

        
    }


    
}
