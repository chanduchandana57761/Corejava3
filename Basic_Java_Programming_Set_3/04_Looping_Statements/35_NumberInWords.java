import java.util.Scanner;
public class NumberInWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        if (n == 0) {
            System.out.println("Zero");
            return;
        }
        if (n < 0) {
            System.out.print("Minus ");
            n = -n;
        }
        long divisor = 1;
        while (n / divisor >= 10) divisor *= 10;
        String[] words = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
        while (divisor > 0) {
            int digit = (int)(n / divisor);
            System.out.print(words[digit] + " ");
            n %= divisor;
            divisor /= 10;
        }
    }
}
