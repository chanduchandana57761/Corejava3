import java.util.Scanner;
public class DisariumNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), temp = n, count = 0;
        while (temp > 0) { count++; temp /= 10; }
        temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 1; i <= count; i++) power *= digit;
            sum += power;
            count--;
            temp /= 10;
        }
        if (sum == n) System.out.println("Disarium number");
        else System.out.println("Not a Disarium number");
    }
}
