import java.util.Scanner;
public class WorkingHours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter login hour and minute: ");
        int lh = sc.nextInt(), lm = sc.nextInt();
        System.out.print("Enter logout hour and minute: ");
        int oh = sc.nextInt(), om = sc.nextInt();
        int login = lh * 60 + lm;
        int logout = oh * 60 + om;
        int total = logout - login;
        if (total < 0) total += 24 * 60;
        System.out.println("Working time: " + total / 60 + " hours " + total % 60 + " minutes");
    }
}
