

public class ArrayOps 
{
    int[] array;
    int length;
    int rtIndex;

    public ArrayOps()
    {
        length = 5;
        array = new int[length];
        rtIndex = 0;

    }

    // insert AT end
    public void insertATEnd(int value)
    {
        //Array is full
        if(rtIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            array[rtIndex] = value;
            rtIndex++;
        }
    }

    public void insertAtStart(int value)
    {
        if(rtIndex == length)
        {
            System.out.println("Array is full");
            return;
        }
        else
        {
            for(int i = rtIndex; i>=0; i--)
            {
                array[i+1]=array[i];

            }
            array[0] = value;
            rtIndex++; // increase size as we have inserted one element

        }
    }


    // insert at any position
    public void insertAtAnyPosition(int position, int value)
    {
        if(rtIndex == length)
        {
            System.out.println("ARray is full");
        }

        if(position<0 || position > rtIndex)
        {
            System.out.println("position is invalid");
        }

        for(int i = rtIndex-1; i>=position; i--)
        {
            array[i+1] = array[i];
        }
        array[position] = value;
        rtIndex++;

        // shift and insert
    }

    public  void deleteFromEnd()
    {
        if(rtIndex == 0)
        {
            System.out.println("Empty");
            return;
        }

        rtIndex--;
        array[rtIndex] = 0;
    }

    public  void deleteFromStart()
    {
        if(rtIndex == 0)
        {
            System.out.println("empty");
        }

        for(int i = 0; i<rtIndex-1; i++)
        {
            array[i] = array[i+1];

        }
        rtIndex--;
        array[rtIndex] =0;
    }

    public  void deleteFromAnyPosition(int position)
    {
        if(rtIndex == 0)
        {
            System.out.println("Empty");
            return;
        }

        if(position<0 || position > rtIndex)
        {
            System.out.println("position is invalid");
            return;
        }

        for (int i = position; i < rtIndex - 1; i++)
        {
            array[i] = array[i + 1];
        }
        rtIndex--;
        array[rtIndex] = 0;
    }

    public void printElements()
    {
        System.out.println("Index\tValue");
        for(int i =0; i<length; i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("Size " + rtIndex);
        System.out.println();
    }
}

    