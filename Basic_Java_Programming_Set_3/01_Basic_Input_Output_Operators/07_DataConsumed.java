import java.util.Scanner;
public class DataConsumed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter MB and KB: ");
        double mb = sc.nextDouble(), kb = sc.nextDouble();
        double gb = (mb + kb / 1024.0) / 1024.0;
        System.out.println("Total data = " + gb + " GB");
    }
}
