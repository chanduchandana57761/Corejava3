import java.util.Scanner;
public class ValidTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hour and minute: ");
        int hour = sc.nextInt(), minute = sc.nextInt();
        if (hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59)
            System.out.println("Valid time");
        else System.out.println("Invalid time");
    }
}
