import java.util.Scanner;
public class ExactlyThreeFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        for (int i = 2; i * i <= n; i++) {
            boolean prime = true;
            for (int j = 2; j * j <= i; j++)
                if (i % j == 0) prime = false;
            if (prime && i * i <= n) System.out.println(i * i);
        }
    }
}
