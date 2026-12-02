import java.util.Scanner;
public class TrafficSignal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter signal (RED/YELLOW/GREEN): ");
        String signal = sc.next().toUpperCase();
        switch (signal) {
            case "RED": System.out.println("Stop"); break;
            case "YELLOW": System.out.println("Get ready"); break;
            case "GREEN": System.out.println("Go"); break;
            default: System.out.println("Invalid signal");
        }
    }
}
