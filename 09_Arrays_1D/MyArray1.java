public class MyArray1 
{
    public static void main(String[] args) 
    {
        ArrayOps myArray = new ArrayOps();
        /*System.out.println("Initial ARray");

        myArray.printElements();

        myArray.insertATEnd(10);
        
        myArray.insertATEnd(20);
        System.out.println("after insert 10 and 20");

        myArray.printElements();

        System.out.println("after insert 5 and 30");

        myArray.insertAtStart(5);
        myArray.insertAtStart(30);

        myArray.printElements();

        System.out.println("after insert 100 at 2 position");

        myArray.insertAtAnyPosition(2, 100);

        myArray.printElements();*/

        int[] array = {10,20,30,40,50};

        myArray.deleteFromEnd();
        System.out.println("After deleteing the element from end");
        myArray.printElements();

        
    }
    
}

    

