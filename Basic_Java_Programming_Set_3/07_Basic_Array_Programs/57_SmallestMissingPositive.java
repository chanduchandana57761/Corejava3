import java.util.Scanner;
public class SmallestMissingPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int missing = 1;
        while (true) {
            boolean found = false;
            for (int x : a) if (x == missing) found = true;
            if (!found) break;
            missing++;
        }
        System.out.println("Smallest missing positive = " + missing);
    }
}
