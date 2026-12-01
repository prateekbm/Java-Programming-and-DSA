import java.util.*;
public class MinimumSeatingCapacity 
{
    public static int minimumChairs(int[] arrivalPassenger)
    {
        //First sort arrays in descendind order
        Arrays.sort(arrivalPassenger);

        int n = arrivalPassenger.length;
        
        int[] arrivalMinutes = new int[n];
        int[] departureMinutes = new int[n];
        
        for(int i = 0; i< n; i++)
        {

            int hours = arrivalPassenger[i] / 100;
            int minutes = arrivalPassenger[i] % 100;

            arrivalMinutes[i] = hours * 60 + minutes;
            departureMinutes[i] = arrivalMinutes[i] + 10;



        }

        int seats =0;
        int maxSeats = 0;
        int j=0;

        for(int i = 0; i < n; i++)
        {
            while(j < i && departureMinutes[j] <= arrivalMinutes[i])
            {
                seats--;
                j++;
            }

            seats++;
            maxSeats = Math.max(maxSeats, seats);

        }

        return maxSeats;




    }
    public static void main(String[] args) 
    {
        int[] arrivalPassenger = {600, 600, 601, 601, 601,615, 616, 616, 617, 617 };
        int result = minimumChairs(arrivalPassenger);
        System.out.println("Minimum chairs required is : " + result);
        
    }
    
}
