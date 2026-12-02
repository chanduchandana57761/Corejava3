import java.util.Scanner;
public class SplitBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter restaurant bill: ");
        double bill = sc.nextDouble();
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        if (people > 0)
            System.out.println("Each person should pay Rs. " + (bill / people));
        else
            System.out.println("Number of people must be positive");
    }
}
