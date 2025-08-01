import java.util.Scanner;

public class ConvertTime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         int totalSeconds = sc.nextInt();
         int hours = totalSeconds / 3600;
         int minutes = (totalSeconds % 3600) / 60;
         int seconds = totalSeconds % 60;
         System.out.println("hours:"+hours);
         System.out.println("minutes:"+minutes);
         System.out.println("seconds:"+seconds);
 
    }
}
