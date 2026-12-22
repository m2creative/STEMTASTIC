import java.util.Scanner;

public class Challenge {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("How tall are you, in centimeters?");
        int height = input.nextInt();

        // TODO 1: If height is 120 or more, print "You can ride!"
        // TODO 2: Otherwise, print "Not yet!"
        // TODO 3: Also print how many more centimeters they need to grow.
        System.out.println("You typed " + height);
    }
}
