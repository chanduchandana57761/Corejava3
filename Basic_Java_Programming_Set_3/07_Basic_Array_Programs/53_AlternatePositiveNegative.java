import java.util.Scanner;
public class AlternatePositiveNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int k = 0;
        for (int x : a) if (x >= 0 && k < n) result[k++] = x;
        for (int x : a) if (x < 0 && k < n) result[k++] = x;
        for (int i = 0; i < n; i += 2) {
            if (i + 1 < n && result[i] < 0) {
                for (int j = i + 1; j < n; j++) if (result[j] >= 0) {
                    int t = result[i]; result[i] = result[j]; result[j] = t; break;
                }
            }
            if (i + 1 < n && result[i + 1] >= 0) {
                for (int j = i + 2; j < n; j++) if (result[j] < 0) {
                    int t = result[i + 1]; result[i + 1] = result[j]; result[j] = t; break;
                }
            }
        }
        for (int x : result) System.out.print(x + " ");
    }
}
