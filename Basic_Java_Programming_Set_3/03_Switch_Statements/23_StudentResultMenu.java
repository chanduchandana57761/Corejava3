import java.util.Scanner;
public class StudentResultMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of 3 subjects: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        int total = a + b + c;
        double average = total / 3.0;
        System.out.println("1.Total 2.Average 3.Grade");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1: System.out.println("Total = " + total); break;
            case 2: System.out.println("Average = " + average); break;
            case 3:
                if (average >= 90) System.out.println("Grade A");
                else if (average >= 75) System.out.println("Grade B");
                else if (average >= 50) System.out.println("Grade C");
                else System.out.println("Fail");
                break;
            default: System.out.println("Invalid option");
        }
    }
}
