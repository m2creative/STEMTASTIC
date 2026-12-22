import java.util.ArrayList;

public class PlantTracker {
    public static void main(String[] args) {
        ArrayList<Integer> heights = new ArrayList<>();
        heights.add(2);
        heights.add(5);
        heights.add(9);
        heights.add(14);

        System.out.println("First height: " + heights.get(0) + " cm");
        System.out.println("Measurements: " + heights.size());

        for (int height : heights) {
            // "*".repeat(5) makes *****
            System.out.println("*".repeat(height) + " " + height + " cm");
        }

        int last = heights.get(heights.size() - 1);
        System.out.println("It grew " + (last - heights.get(0)) + " cm!");
    }
}
