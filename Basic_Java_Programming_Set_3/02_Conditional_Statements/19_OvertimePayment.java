import java.util.Scanner;
public class OvertimePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total hours worked: ");
        int hours = sc.nextInt();
        System.out.print("Enter overtime rate per hour: ");
        double rate = sc.nextDouble();
        int overtime = Math.max(0, hours - 40);
        System.out.println("Overtime hours = " + overtime);
        System.out.println("Overtime payment = Rs. " + (overtime * rate));
    }
}
