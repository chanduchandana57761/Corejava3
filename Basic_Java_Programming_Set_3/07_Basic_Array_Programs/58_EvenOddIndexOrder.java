import java.util.Arrays;
import java.util.Scanner;
public class EvenOddIndexOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Arrays.sort(a);
        int[] result = new int[n];
        int small = 0, large = n - 1;
        for (int i = 0; i < n; i++) {
            if (i % 2 == 0) result[i] = a[small++];
            else result[i] = a[large--];
        }
        for (int x : result) System.out.print(x + " ");
    }
}
