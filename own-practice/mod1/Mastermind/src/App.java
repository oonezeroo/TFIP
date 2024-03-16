import java.util.*;

public class App {
    private static final int CODE_LENGTH = 4; // Length of the secret code
    private static final int MAX_ATTEMPTS = 10; // Maximum number of attempts allowed

    private static final char[] COLORS = {'R', 'G', 'B', 'Y', 'O', 'P'}; // Colors available
    private static final Random random = new Random();

    public static void main(String[] args) {
        char[] secretCode = generateSecretCode();
        System.out.println("Welcome to Mastermind! Try to guess the secret code.");

        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            System.out.println("\nAttempt " + attempt + "/" + MAX_ATTEMPTS);
            char[] guess = getGuess();
            String feedback = getFeedback(secretCode, guess);
            System.out.println("Feedback: " + feedback);

            if (Arrays.equals(secretCode, guess)) {
                System.out.println("Congratulations! You guessed the secret code!");
                return;
            }
        }

        System.out.println("Sorry, you've run out of attempts. The secret code was: " + Arrays.toString(secretCode));
    }

    // Generate a random secret code
    private static char[] generateSecretCode() {
        char[] code = new char[CODE_LENGTH];
        for (int i = 0; i < CODE_LENGTH; i++) {
            code[i] = COLORS[random.nextInt(COLORS.length)];
        }
        return code;
    }

    // Prompt the user for a guess
    private static char[] getGuess() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your guess (4 colors, e.g., RGBY): ");
        String input = scanner.nextLine().toUpperCase();
        while (input.length() != CODE_LENGTH || !isValidInput(input)) {
            System.out.print("Invalid input. Please enter exactly " + CODE_LENGTH + " colors: ");
            input = scanner.nextLine().toUpperCase();
        }
        return input.toCharArray();
    }

    // Check if the input guess is valid
    private static boolean isValidInput(String input) {
        for (char c : input.toCharArray()) {
            if (Arrays.binarySearch(COLORS, c) < 0) {
                return false;
            }
        }
        return true;
    }

    // Provide feedback on the guess
    private static String getFeedback(char[] secretCode, char[] guess) {
        StringBuilder feedback = new StringBuilder();
        boolean[] visited = new boolean[CODE_LENGTH];
        
        // Check for exact matches (right color, right position)
        for (int i = 0; i < CODE_LENGTH; i++) {
            if (secretCode[i] == guess[i]) {
                feedback.append('X');
                visited[i] = true;
            }
        }

        // Check for partial matches (right color, wrong position)
        for (int i = 0; i < CODE_LENGTH; i++) {
            if (!visited[i]) {
                for (int j = 0; j < CODE_LENGTH; j++) {
                    if (!visited[j] && secretCode[i] == guess[j]) {
                        feedback.append('O');
                        visited[j] = true;
                        break;
                    }
                }
            }
        }

        // Pad feedback with '-' if needed
        while (feedback.length() < CODE_LENGTH) {
            feedback.append('-');
        }

        return feedback.toString();
    }
}


