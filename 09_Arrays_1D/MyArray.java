public class MyArray 
{
    //METHOD 1 : Print all elements -- learn traversing array

    /*void printElements(int [] arr)
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i] + ",");
            
        }
        System.out.println();
    } 

    // METHOD -- 2 : print 1st middle and last

    void printFirstMidLast(int [] arr)
    {
        System.out.println("First" + arr[0]);
         System.out.println("MIddle" + arr[arr.length/2]);
          System.out.println("last" + arr[arr.length-1]);
          System.out.println();
    }
    void printLength(int [] arr)
    {
        System.out.println(arr.length);
        System.out.println(arr);// address 
    }

    //Method 4 : Modify 3rd element

    void modifyElement(int [] arr)
    {
        arr[2] = 100;
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i] + " ");
            
            
        }
        System.out.println();
        
    }
     

    // METHOD 5 : Demostrate reference copy (copying the array)

    void referenceCopy(int [] arr)
    {
        int[] copy = arr;
        System.out.println("Before");
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i] + ",");
            
        }
        System.out.println();

        
        copy[0] = 100;
        System.out.println("AFTER");
        for (int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }*/



    // METHOD 6 : Different type of Arrays
    void differentTypeArrays(int[] numbers,
                             double[] salaries,
                             char[] grades,
                             boolean [] status,
                             String[] Names)
    {
        System.out.println("INTEGER ARRAY ");
            for(int i = 0; i<numbers.length; i++)
            {
                System.out.println(numbers[i]);
            }
        
            System.out.println();
        
        System.out.println("STRING NAMES");
            for(int i=0; i<Names.length; i++)
            { 
                System.out.println(Names[i]);
  
            }
            System.out.println();
        
        
        System.out.println("BOOLEAN NAMES");
            for(int i=0; i<status.length; i++)
            { 
                System.out.println(status[i]);
  
            }
            System.out.println();
        
        System.out.println("CHARACTER NAMES");
            for(int i=0; i<grades.length; i++)
            { 
                System.out.println(grades[i]);
  
            }
            System.out.println();
        
        System.out.println("DOUBLE NAMES");
            for(int i=0; i<salaries.length; i++)
            { 
                System.out.println(salaries[i]);
  
            }
            System.out.println();
        

            //HW do it for all and print rest of all

    }

    //METHOD 7 : empty array

    void emptyArray(int[] a)
    {
        System.out.println("empty");
        System.out.println("Length" + a.length );

        for(int i = 0; i<a.length; i++)
        {
            System.out.println(a[i]);
        }
    }

    // METHOD 8 : Null array
    void nullArray(int[] b)
    {
        System.out.println("NULL");
        System.out.println(b);
    }





    

    public static void main(String[] args) 
    {
        MyArray obj = new MyArray();

        int[] arr = {10,20,30,40};
         int[] numbers = {10,20,30,40};
         double[] salaries = {25000, 300000, 25.5000, 80000.5 };
         char[] grades = {'c', 'd', 'A'}; 
        boolean[] status = {true, false, true};
        String[] Names = {"pratee", "santosh sir", " amit", "Vishwa"};
        int[] a = {};
        // obj.printElements(arr);
        // obj.printFirstMidLast(arr);
        // obj.printLength(arr);
        // obj.modifyElement(arr);
        // obj.referenceCopy(arr);
        obj.differentTypeArrays(numbers, salaries, grades, status, Names);
        obj.emptyArray(a);
        int[] b = null;
        obj.nullArray(b);
    }
    
}
