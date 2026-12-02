import java.util.Scanner;
public class TotalSeconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter days, hours and minutes: ");
        long days = sc.nextLong(), hours = sc.nextLong(), minutes = sc.nextLong();
        long seconds = days * 86400 + hours * 3600 + minutes * 60;
        System.out.println("Total seconds = " + seconds);
    }
}
