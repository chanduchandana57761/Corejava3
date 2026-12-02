import java.util.Scanner;
public class SmithNumber {
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) { sum += n % 10; n /= 10; }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), temp = n, factorSum = 0;
        if (n < 4) { System.out.println("Not a Smith number"); return; }
        for (int i = 2; i <= temp; i++) {
            while (temp % i == 0) {
                factorSum += digitSum(i);
                temp /= i;
            }
        }
        if (factorSum == digitSum(n)) System.out.println("Smith number");
        else System.out.println("Not a Smith number");
    }
}
