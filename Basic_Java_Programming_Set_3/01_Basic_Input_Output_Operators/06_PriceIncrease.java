import java.util.Scanner;
public class PriceIncrease {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter old price: ");
        double oldPrice = sc.nextDouble();
        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();
        if (oldPrice > 0) {
            double percentage = ((newPrice - oldPrice) / oldPrice) * 100;
            System.out.println("Percentage change = " + percentage + "%");
        } else System.out.println("Old price must be greater than zero");
    }
}
