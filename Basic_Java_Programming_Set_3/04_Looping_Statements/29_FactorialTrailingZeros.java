import java.util.Scanner;
public class FactorialTrailingZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), count = 0;
        while (n > 0) {
            n /= 5;
            count += n;
        }
        System.out.println("Trailing zeros = " + count);
    }
}
