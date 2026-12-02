import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double p = sc.nextDouble();
        System.out.print("Enter annual interest rate: ");
        double rate = sc.nextDouble();
        System.out.print("Enter number of years: ");
        double years = sc.nextDouble();
        double interest = p * rate * years / 100;
        System.out.println("Interest = " + interest);
        System.out.println("Final balance = " + (p + interest));
    }
}
