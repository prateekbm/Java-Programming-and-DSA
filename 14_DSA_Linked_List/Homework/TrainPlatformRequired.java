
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

    // Insert at End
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

    // Find Minimum Platforms
    int findPlatforms(Node firstArrival, Node departedTime)
        {
             // Test Case 1: Both lists are empty
        if(firstArrival == null && departedTime == null)
        {
            return 0;
        }
    
        // Test Case 2: Arrival list is empty
        if(firstArrival == null)
        {
            return 0;
        }
    
       
    
        // Test Case 4: Only one train
        if(firstArrival.next == null && departedTime.next == null)
        {
            return 1;
        }

        Node arrival = firstArrival;
        Node departure = departedTime;

        int platforms = 0;
        int maxPlatforms = 0;

        while(arrival != null && departure != null)
        {
            if(arrival.data <= departure.data)
            {
                platforms++;

                if(platforms > maxPlatforms)
                {
                    maxPlatforms = platforms;
                }

                arrival = arrival.next;
            }
            else
            {
                platforms--;
                departure = departure.next;
            }
        }

        return maxPlatforms;
    }

    public static void main(String[] args) 
    {
        TrainPlatformRequired arrivalTimes = new TrainPlatformRequired();
        TrainPlatformRequired departureTimes = new TrainPlatformRequired();

        // Arrival Times
        arrivalTimes.inserAtEnd(900);
        arrivalTimes.inserAtEnd(940);
        arrivalTimes.inserAtEnd(950);
        arrivalTimes.inserAtEnd(1100);
        arrivalTimes.inserAtEnd(1500);
        arrivalTimes.inserAtEnd(1800);

        // Departure Times
        departureTimes.inserAtEnd(910);
        departureTimes.inserAtEnd(1200);
        departureTimes.inserAtEnd(1120);
        departureTimes.inserAtEnd(1130);
        departureTimes.inserAtEnd(1900);
        departureTimes.inserAtEnd(2000);

        int result = arrivalTimes.findPlatforms(
            arrivalTimes.head,
            departureTimes.head
        );

        System.out.println("Minimum Platforms Required: " + result);
    }
}
