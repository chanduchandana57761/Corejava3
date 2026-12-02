import java.util.Scanner;
public class NextPalindrome {
    static boolean palindrome(int n) {
        int temp = n, reverse = 0;
        while (temp > 0) { reverse = reverse * 10 + temp % 10; temp /= 10; }
        return n == reverse;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt() + 1;
        while (!palindrome(n)) n++;
        System.out.println("Next palindrome = " + n);
    }
}
