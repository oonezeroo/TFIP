import java.io.Console;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome.");
        // console
        Console cons = System.console();
        // input with >
        while (true) {
            String input = cons.readLine("> ");
            if (input.toLowerCase().equals("exit")) {
                break;
            } else
                evaluateWithLastResult(input);
        }
        System.out.println("Bye bye!");
    }

    // calculate and save result to $last
    public static void evaluateWithLastResult(String input) {
        try {
            String[] inputArray = input.split(" ");
            double $last = evaluate(inputArray);
            System.out.println($last);
        } catch (ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
        }

    }

    // parse to double and evaluate
    public static double evaluate(String[] inputArray) {

        double result = Double.parseDouble(inputArray[0]);
        double num2 = Double.parseDouble(inputArray[2]);
        String operator = inputArray[1];

        switch (operator) {
            case "+":
                result += num2;
                break;
            case "-":
                result -= num2;
                break;
            case "*":
                result *= num2;
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("Not divisible by zero");
                    break;
                } else
                    result /= num2;
                break;
            default:
                System.out.println("invalid operation");
                break;
        }
        return result;

    }
}
