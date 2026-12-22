import java.util.ArrayList;

public class Challenge {
    public static void main(String[] args) {
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(24);
        temperatures.add(21);
        temperatures.add(17);

        int total = 0;
        int hottest = temperatures.get(0);

        for (int temperature : temperatures) {
            // TODO 1: Add temperature to total.
            // TODO 2: If temperature is bigger than hottest, update hottest.
        }

        System.out.println("Total: " + total);
        System.out.println("Hottest: " + hottest);
        // TODO 3: Print the average. Hint: total / 4.0
    }
}
