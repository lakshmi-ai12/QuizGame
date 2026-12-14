import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizGame {
    static final int TIME_LIMIT = 15; // seconds
    static final Path HIGH_SCORE_FILE = Path.of("highscore.txt");

    // {question, correct answer, 3 wrong answers}
    static final String[][] QUESTIONS = {
        {"What is the capital of India?", "New Delhi", "Mumbai", "Chennai", "Kolkata"},
        {"What is the capital of Tamil Nadu?", "Chennai", "Madurai", "Coimbatore", "Trichy"},
        {"What is 5 * 6?", "30", "11", "25", "56"},
        {"Which planet is closest to the Sun?", "Mercury", "Venus", "Earth", "Mars"},
        {"Who wrote the Thirukkural?", "Thiruvalluvar", "Bharathiyar", "Kambar", "Avvaiyar"},
        {"What is the chemical formula of water?", "H2O", "CO2", "O2", "NaCl"},
        {"What is the national bird of India?", "Peacock", "Parrot", "Eagle", "Sparrow"},
        {"How many days are there in a leap year?", "366", "364", "365", "367"},
        {"Which method is the entry point of a Java program?", "main", "start", "run", "init"},
        {"Which is the largest ocean?", "Pacific", "Atlantic", "Indian", "Arctic"},
        {"Which part is called the brain of a computer?", "CPU", "RAM", "Hard disk", "Monitor"},
        {"What is the sum of the angles in a triangle?", "180", "90", "270", "360"},
    };

    static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== QUIZ GAME === (" + TIME_LIMIT + " seconds per question)");
        System.out.println("High score: " + readHighScore());

        do {
            play();
            System.out.print("\nPlay again? (y/n): ");
        } while (input.nextLine().trim().equalsIgnoreCase("y"));

        System.out.println("Bye!");
    }

    static void play() {
        List<String[]> questions = new ArrayList<>(Arrays.asList(QUESTIONS));
        Collections.shuffle(questions);
        int score = 0;

        for (int n = 0; n < questions.size(); n++) {
            String[] q = questions.get(n);
            String answer = q[1];
            List<String> options = new ArrayList<>(Arrays.asList(q).subList(1, q.length));
            Collections.shuffle(options);

            System.out.println("\nQ" + (n + 1) + ". " + q[0]);
            for (int i = 0; i < options.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + options.get(i));
            }

            long start = System.currentTimeMillis();
            int choice = getChoice();

            if (System.currentTimeMillis() - start > TIME_LIMIT * 1000L) {
                System.out.println("Time's up! Correct answer: " + answer);
            } else if (options.get(choice).equals(answer)) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + answer);
            }
        }

        System.out.println("\nYour score: " + score + "/" + questions.size());
        saveHighScore(score);
    }

    static int getChoice() {
        while (true) {
            System.out.print("Your answer (1-4): ");
            String choice = input.nextLine().trim();
            if (choice.matches("[1-4]")) {
                return Integer.parseInt(choice) - 1;
            }
            System.out.println("Please type only 1, 2, 3 or 4.");
        }
    }

    static int readHighScore() {
        try {
            return Integer.parseInt(Files.readString(HIGH_SCORE_FILE).trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    static void saveHighScore(int score) {
        if (score <= readHighScore()) {
            System.out.println("High score: " + readHighScore());
            return;
        }
        try {
            Files.writeString(HIGH_SCORE_FILE, String.valueOf(score));
            System.out.println("New high score!");
        } catch (IOException e) {
            System.out.println("Could not save the high score.");
        }
    }
}