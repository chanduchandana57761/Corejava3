import java.util.Scanner;
public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter attended classes: ");
        int attended = sc.nextInt();
        System.out.print("Enter conducted classes: ");
        int conducted = sc.nextInt();
        if (conducted > 0)
            System.out.println("Attendance = " + (attended * 100.0 / conducted) + "%");
        else System.out.println("Conducted classes must be greater than zero");
    }
}
