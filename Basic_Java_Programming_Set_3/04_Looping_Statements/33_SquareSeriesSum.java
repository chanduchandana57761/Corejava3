import java.util.Scanner;
public class SquareSeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i++) sum += i * i;
        System.out.println("Sum = " + sum);
    }
}
