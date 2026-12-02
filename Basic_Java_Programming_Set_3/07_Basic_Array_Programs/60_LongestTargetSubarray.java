import java.util.HashMap;
import java.util.Scanner;
public class LongestTargetSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int sum = 0, longest = 0, start = -1;
        for (int i = 0; i < n; i++) {
            sum += a[i];
            if (map.containsKey(sum - target)) {
                int length = i - map.get(sum - target);
                if (length > longest) {
                    longest = length;
                    start = map.get(sum - target) + 1;
                }
            }
            if (!map.containsKey(sum)) map.put(sum, i);
        }
        if (longest == 0) System.out.println("No subarray found");
        else {
            System.out.println("Longest subarray length = " + longest);
            System.out.print("Subarray: ");
            for (int i = start; i < start + longest; i++) System.out.print(a[i] + " ");
        }
    }
}
