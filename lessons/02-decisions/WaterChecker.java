import java.util.Scanner;

public class WaterChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("How hot is the water, in Celsius? Type a whole number:");
        int temperature = input.nextInt();

        if (temperature <= 0) {
            System.out.println("It's ice!");
        } else if (temperature < 100) {
            System.out.println("It's liquid water.");
        } else {
            System.out.println("It's steam!");
        }
    }
}
