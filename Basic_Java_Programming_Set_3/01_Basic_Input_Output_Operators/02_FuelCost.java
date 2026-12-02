import java.util.Scanner;
public class FuelCost {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance in km: ");
        double distance = sc.nextDouble();
        System.out.print("Enter mileage (km per litre): ");
        double mileage = sc.nextDouble();
        System.out.print("Enter fuel price per litre: ");
        double price = sc.nextDouble();
        double cost = (distance / mileage) * price;
        System.out.println("Fuel cost = Rs. " + cost);
    }
}
