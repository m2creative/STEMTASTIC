import java.util.Scanner;

public class Lesson2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("How tall are you, in centimeters?");
        int height = input.nextInt();

        if (height >= 120) {
            System.out.println("You can ride!");
        } else {
            System.out.println("Not yet!");
            System.out.println("Centimeters to grow: " + (120 - height));
        }
    }
}
