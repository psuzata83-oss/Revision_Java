//24. **Time Converter**

   // Accept time in seconds and convert it into hours, minutes, and remaining seconds.
   
import java.util.Scanner;

class TimeConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sec, hr, min, rem;

        System.out.print("Enter seconds: ");
        sec = sc.nextInt();

        hr = sec / 3600;
        min = (sec % 3600) / 60;
        rem = sec % 60;

        System.out.println("Hours = " + hr);
        System.out.println("Minutes = " + min);
        System.out.println("Remaining Seconds = " + rem);

        
    }
}
