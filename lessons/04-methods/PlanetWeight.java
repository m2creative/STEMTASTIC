public class PlanetWeight {
    public static void main(String[] args) {
        double earthWeight = 40;

        printWeight("the Moon", weightOn(earthWeight, 0.17));
        printWeight("Mars", weightOn(earthWeight, 0.38));
        printWeight("Jupiter", weightOn(earthWeight, 2.5));
    }

    // Works out a weight and gives the answer back.
    static double weightOn(double earthWeight, double gravity) {
        return earthWeight * gravity;
    }

    // Prints a message. It gives nothing back, so it is "void".
    static void printWeight(String place, double weight) {
        System.out.printf("On %s you would weigh %.1f%n", place, weight);
    }
}
