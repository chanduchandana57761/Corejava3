import java.util.Scanner;
public class FoodOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Idli Rs.30  2.Dosa Rs.50  3.Poori Rs.40");
        System.out.print("Choose food item: ");
        int choice = sc.nextInt();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        int price;
        switch (choice) {
            case 1: price = 30; break;
            case 2: price = 50; break;
            case 3: price = 40; break;
            default:
                System.out.println("Invalid item");
                return;
        }
        System.out.println("Total bill = Rs. " + (price * quantity));
    }
}
