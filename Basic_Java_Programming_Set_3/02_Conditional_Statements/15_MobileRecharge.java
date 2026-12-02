import java.util.Scanner;
public class MobileRecharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Rs. 199 plan\n2. Rs. 299 plan\n3. Rs. 399 plan");
        System.out.print("Choose plan: ");
        int choice = sc.nextInt();
        double amount;
        if (choice == 1) amount = 199;
        else if (choice == 2) amount = 299;
        else if (choice == 3) amount = 399;
        else {
            System.out.println("Invalid plan");
            return;
        }
        double tax = amount * 18 / 100;
        System.out.println("Tax = Rs. " + tax);
        System.out.println("Final amount = Rs. " + (amount + tax));
    }
}
