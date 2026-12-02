import java.util.Scanner;
public class LargestPrimeDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt()), largest = -1;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 2 || digit == 3 || digit == 5 || digit == 7)
                if (digit > largest) largest = digit;
            n /= 10;
        }
        if (largest == -1) System.out.println("No prime digit found");
        else System.out.println("Largest prime digit = " + largest);
    }
}
