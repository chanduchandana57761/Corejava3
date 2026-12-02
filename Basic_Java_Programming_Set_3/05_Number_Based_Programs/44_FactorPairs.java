import java.util.Scanner;
public class FactorPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0 && i <= n / i)
                System.out.println(i + " x " + (n / i) + " = " + n);
        }
    }
}
