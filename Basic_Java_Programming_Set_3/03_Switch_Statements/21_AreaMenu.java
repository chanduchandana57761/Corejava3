import java.util.Scanner;
public class AreaMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Square 2.Circle 3.Rectangle 4.Trapezium");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        double area;
        switch (choice) {
            case 1:
                System.out.print("Enter side: ");
                double side = sc.nextDouble();
                area = side * side;
                break;
            case 2:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();
                area = 3.14 * radius * radius;
                break;
            case 3:
                System.out.print("Enter length and breadth: ");
                double length = sc.nextDouble(), breadth = sc.nextDouble();
                area = length * breadth;
                break;
            case 4:
                System.out.print("Enter parallel sides and height: ");
                double a = sc.nextDouble(), b = sc.nextDouble(), h = sc.nextDouble();
                area = (a + b) * h / 2;
                break;
            default:
                System.out.println("Invalid option");
                return;
        }
        System.out.println("Area = " + area);
    }
}
