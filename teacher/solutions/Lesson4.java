public class Lesson4 {
    public static void main(String[] args) {
        System.out.println("Area: " + area(5, 3));
        System.out.println("Perimeter: " + perimeter(5, 3));
    }

    static int area(int width, int height) {
        return width * height;
    }

    static int perimeter(int width, int height) {
        return 2 * (width + height);
    }
}
