import java.util.Scanner;
public class ATMPin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int correctPin = 1234, attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();
            attempts++;
            if (pin == correctPin) {
                System.out.println("PIN verified");
                return;
            }
            System.out.println("Wrong PIN");
        }
        System.out.println("Your card is blocked");
    }
}
