import java.util.Scanner;
public class PronicNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean found = false;
        for (int i = 0; i * (i + 1) <= n; i++) {
            if (i * (i + 1) == n) found = true;
        }
        if (found) System.out.println("Pronic number");
        else System.out.println("Not a Pronic number");
    }
}
