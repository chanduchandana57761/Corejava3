import java.util.Scanner;
public class VotingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if (age >= 25) System.out.println("Can vote and contest in election");
        else if (age >= 18) System.out.println("Can vote but cannot contest");
        else System.out.println("Cannot vote or contest");
    }
}
