import java.util.Scanner;
public class ValidDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day month year: ");
        int day = sc.nextInt(), month = sc.nextInt(), year = sc.nextInt();
        int[] days = {0,31,28,31,30,31,30,31,31,30,31,30,31};
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) days[2] = 29;
        if (month >= 1 && month <= 12 && day >= 1 && day <= days[month])
            System.out.println("Valid date");
        else System.out.println("Invalid date");
    }
}
