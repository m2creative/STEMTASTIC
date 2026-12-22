public class Countdown {
    public static void main(String[] args) {
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
        System.out.println("Blast off!");

        int fuel = 100;
        while (fuel > 0) {
            System.out.println("Fuel left: " + fuel);
            fuel = fuel - 25;
        }
        System.out.println("Out of fuel!");
    }
}
