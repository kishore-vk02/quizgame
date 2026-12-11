import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class quiz {
    private static final Path HIGH_SCORE_FILE = Paths.get("highscore.txt");

    private static class Question {
        private final String prompt;
        private final List<String> options;
        private final int correctAnswer;

        private Question(String prompt, int correctAnswer, String... options) {
            this.prompt = prompt;
            this.options = Arrays.asList(options);
            this.correctAnswer = correctAnswer;
        }
    }

    public static void main(String[] args) {
        List<Question> questions = new ArrayList<Question>(Arrays.asList(
            new Question("Which planet is known as the Red Planet?", 1,
                "Venus", "Mars", "Jupiter", "Mercury"),
            new Question("What is the largest ocean on Earth?", 2,
                "Atlantic Ocean", "Indian Ocean", "Pacific Ocean", "Arctic Ocean"),
            new Question("How many sides does a hexagon have?", 2,
                "Five", "Seven", "Six", "Eight"),
            new Question("What is the chemical symbol for gold?", 0,
                "Au", "Ag", "Gd", "Go"),
            new Question("Which animal is the largest mammal?", 3,
                "African elephant", "Giraffe", "Hippopotamus", "Blue whale"),
            new Question("What is the capital of Japan?", 1,
                "Kyoto", "Tokyo", "Osaka", "Nagoya"),
            new Question("Which gas do plants absorb from the atmosphere?", 2,
                "Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen"),
            new Question("How many minutes are in two hours?", 0,
                "120", "100", "90", "150"),
            new Question("Which instrument has keys, pedals, and strings?", 3,
                "Violin", "Flute", "Drum", "Piano"),
            new Question("What is the closest star to Earth?", 1,
                "Sirius", "The Sun", "Proxima Centauri", "Vega")
        ));

        int highScore = loadHighScore();
        System.out.println("Welcome to the quiz!");
        System.out.println("High score: " + highScore + " / " + questions.size());
        Collections.shuffle(questions);

        int score = 0;
        try (Scanner input = new Scanner(System.in)) {
            for (int i = 0; i < questions.size(); i++) {
                Question question = questions.get(i);
                System.out.println();
                System.out.println("Question " + (i + 1) + ": " + question.prompt);
                for (int j = 0; j < question.options.size(); j++) {
                    System.out.println((j + 1) + ". " + question.options.get(j));
                }

                int answer = readAnswer(input, question.options.size());
                if (answer == -1) {
                    System.out.println("\nInput ended. The quiz was not completed; score not saved.");
                    return;
                }
                if (answer == question.correctAnswer) {
                    System.out.println("That's right!");
                    score++;
                } else {
                    System.out.println("Not quite. The correct answer is "
                        + (question.correctAnswer + 1) + ". "
                        + question.options.get(question.correctAnswer) + ".");
                }
            }
        }

        double percentage = score * 100.0 / questions.size();
        System.out.println("\nQuiz complete!");
        System.out.println("Score: " + score + " / " + questions.size());
        System.out.printf("Percentage: %.1f%%%n", percentage);
        if (percentage == 100.0) {
            System.out.println("Excellent work!");
        } else if (percentage >= 70.0) {
            System.out.println("Great job!");
        } else if (percentage >= 40.0) {
            System.out.println("Good effort. Keep practicing!");
        } else {
            System.out.println("Keep studying and try again!");
        }

        int updatedHighScore = Math.max(score, highScore);
        saveHighScore(updatedHighScore);
        System.out.println("High score: " + updatedHighScore + " / " + questions.size());
    }

    private static int readAnswer(Scanner input, int optionCount) {
        while (true) {
            System.out.print("Your answer (1-" + optionCount + "): ");
            if (!input.hasNextLine()) {
                return -1;
            }

            String line = input.nextLine().trim();
            try {
                int answer = Integer.parseInt(line);
                if (answer >= 1 && answer <= optionCount) {
                    return answer - 1;
                }
            } catch (NumberFormatException exception) {
                // Prompt again for an integer within the displayed option range.
            }
            System.out.println("Please enter a number from 1 to " + optionCount + ".");
        }
    }

    private static int loadHighScore() {
        if (!Files.exists(HIGH_SCORE_FILE)) {
            return 0;
        }
        try {
            List<String> lines = Files.readAllLines(HIGH_SCORE_FILE, StandardCharsets.UTF_8);
            if (lines.size() == 1) {
                int score = Integer.parseInt(lines.get(0).trim());
                if (score >= 0) {
                    return score;
                }
            }
            System.out.println("Warning: high score file is invalid; starting from 0.");
        } catch (IOException exception) {
            System.out.println("Could not read high score: " + exception.getMessage());
        } catch (NumberFormatException exception) {
            System.out.println("Warning: high score file is invalid; starting from 0.");
        }
        return 0;
    }

    private static void saveHighScore(int score) {
        try {
            Files.write(HIGH_SCORE_FILE, Arrays.asList(Integer.toString(score)), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            System.out.println("Could not save high score: " + exception.getMessage());
        }
    }
}
