public class Challenge {
    public static void main(String[] args) {
        Pet pet = new Pet("Pixel");
        pet.feed();
        // TODO 3: Make the pet play twice.
        // TODO 4: Make a second pet with a different name and feed it.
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
        // TODO 1: Add 1 to happiness before printing.
        System.out.println(name + " eats. Happiness: " + happiness);
    }

    // TODO 2: Write a method called play that adds 2 to happiness
    // and prints a message.
}
