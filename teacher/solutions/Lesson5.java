import java.util.ArrayList;

public class Lesson5 {
    public static void main(String[] args) {
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(24);
        temperatures.add(21);
        temperatures.add(17);

        int total = 0;
        int hottest = temperatures.get(0);

        for (int temperature : temperatures) {
            total = total + temperature;
            if (temperature > hottest) {
                hottest = temperature;
            }
        }

        System.out.println("Total: " + total);
        System.out.println("Hottest: " + hottest);
        // 4.0 matches the hint. temperatures.size() is better, because it
        // still works when the list changes; (double) keeps the decimals.
        System.out.println("Average: " + (double) total / temperatures.size());
    }
}
