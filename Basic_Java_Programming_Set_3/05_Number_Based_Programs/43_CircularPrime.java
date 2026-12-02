import java.util.Scanner;
public class CircularPrime {
    static boolean prime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), rotations = String.valueOf(n).length();
        int value = n;
        boolean result = true;
        int power = 1;
        for (int i = 1; i < rotations; i++) power *= 10;
        for (int i = 0; i < rotations; i++) {
            if (!prime(value)) result = false;
            value = (value % 10) * power + value / 10;
        }
        if (result) System.out.println("Circular prime");
        else System.out.println("Not a circular prime");
    }
}
