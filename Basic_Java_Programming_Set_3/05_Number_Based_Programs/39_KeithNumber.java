import java.util.Scanner;
public class KeithNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), temp = n, count = 0;
        while (temp > 0) { count++; temp /= 10; }
        int[] a = new int[count];
        temp = n;
        for (int i = count - 1; i >= 0; i--) { a[i] = temp % 10; temp /= 10; }
        int next = 0;
        while (next < n) {
            next = 0;
            for (int x : a) next += x;
            if (next == n) break;
            for (int i = 0; i < count - 1; i++) a[i] = a[i + 1];
            a[count - 1] = next;
        }
        if (next == n) System.out.println("Keith number");
        else System.out.println("Not a Keith number");
    }
}
