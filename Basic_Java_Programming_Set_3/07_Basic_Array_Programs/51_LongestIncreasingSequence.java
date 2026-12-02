import java.util.Scanner;
public class LongestIncreasingSequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int best = 0, count = 0, end = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || a[i] > a[i - 1]) count++;
            else count = 1;
            if (count > best) { best = count; end = i; }
        }
        System.out.println("Longest sequence:");
        for (int i = end - best + 1; i <= end; i++) System.out.print(a[i] + " ");
    }
}
