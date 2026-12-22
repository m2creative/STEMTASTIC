public class Lesson6 {
    public static void main(String[] args) {
        Pet pet = new Pet("Pixel");
        pet.feed();
        pet.play();
        pet.play();

        Pet second = new Pet("Biscuit");
        second.feed();
    }
}

class Pet {
    String name;
    int happiness;

    Pet(String name) {
        this.name = name;
        this.happiness = 5;
    }

    void feed() {
        happiness = happiness + 1;
        System.out.println(name + " eats. Happiness: " + happiness);
    }

    void play() {
        happiness = happiness + 2;
        System.out.println(name + " plays. Happiness: " + happiness);
    }
}
