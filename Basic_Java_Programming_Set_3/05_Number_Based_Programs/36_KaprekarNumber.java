import java.util.Scanner;
public class KaprekarNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        if (n < 1) {
            System.out.println("Not a Kaprekar number");
            return;
        }
        int digits = String.valueOf(n).length();
        long square = n * n;
        long divisor = 1;
        for (int i = 0; i < digits; i++) divisor *= 10;
        long left = square / divisor, right = square % divisor;
        if (left + right == n) System.out.println("Kaprekar number");
        else System.out.println("Not a Kaprekar number");
    }
}
