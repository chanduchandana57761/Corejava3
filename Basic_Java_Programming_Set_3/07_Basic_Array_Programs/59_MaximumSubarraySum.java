import java.util.Scanner;
public class MaximumSubarraySum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int current = a[0], maximum = a[0];
        for (int i = 1; i < n; i++) {
            current = Math.max(a[i], current + a[i]);
            maximum = Math.max(maximum, current);
        }
        System.out.println("Maximum subarray sum = " + maximum);
    }
}
