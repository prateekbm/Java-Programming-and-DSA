public class SumOfElements 
{
    static void sumOfElements(int[] arr)
    {
        int sum = 0;
        for(int i =0; i<arr.length; i++)
        {
            sum+=arr[i];
        }
        System.out.println(sum);

    }
  public static void main(String[] args) 
  {
     int[] arr = {10,20,30,40};
    //  SumOfElements obj = new SumOfElements();
     sumOfElements(arr);

  }    
}
