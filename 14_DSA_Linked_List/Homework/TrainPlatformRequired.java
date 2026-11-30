public class TrainPlatformRequired 
{
    private Node head;
    private int count;

    public TrainPlatformRequired()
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

    Node findPlatforms(Node firstArrival, Node departedTime)
    {
        

    }







    public static void main(String[] args) 
    {
        TrainPlatformRequired arrivalTimes = new TrainPlatformRequired();
        TrainPlatformRequired departureTimes = new TrainPlatformRequired();


        
    }
    
}
