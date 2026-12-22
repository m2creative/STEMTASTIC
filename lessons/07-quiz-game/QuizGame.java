import java.util.ArrayList;
import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<Question> questions = new ArrayList<>();
        questions.add(new Question("How many planets are in our solar system?", 8));
        questions.add(new Question("How many legs does an insect have?", 6));
        questions.add(new Question("At what Celsius temperature does water freeze?", 0));

        int score = 0;
        for (Question question : questions) {
            System.out.println(question.text);
            int guess = readNumber(input);

            if (question.isCorrect(guess)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Not quite. The answer is " + question.answer);
            }
        }

        System.out.println("You got " + score + " out of " + questions.size());
    }

    // Keeps asking until the player types a whole number.
    static int readNumber(Scanner input) {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException error) {
                System.out.println("Please type a whole number, like 7:");
            }
        }
    }
}

class Question {
    String text;
    int answer;

    Question(String text, int answer) {
        this.text = text;
        this.answer = answer;
    }

    boolean isCorrect(int guess) {
        return guess == answer;
    }
}
