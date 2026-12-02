import java.util.Scanner;
public class ExactlyOneMultiple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        boolean by4 = n % 4 == 0, by6 = n % 6 == 0;
        if (by4 ^ by6) System.out.println("Multiple of exactly one of 4 and 6");
        else System.out.println("Not a multiple of exactly one");
    }
}
