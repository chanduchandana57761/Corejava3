import java.util.Scanner;
public class RemainingBalance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter available amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        double total = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter price of product " + i + ": ");
            total += sc.nextDouble();
        }
        System.out.println("Total cost = " + total);
        System.out.println("Remaining balance = " + (amount - total));
    }
}
