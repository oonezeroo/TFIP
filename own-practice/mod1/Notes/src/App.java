import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        /////////// SCANNER ///////////
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter your name: ");
        // the useDelimiter(" ") method sets the delimiter pattern to space, so each
        // word entered by the user will be considered a separate token.
        scan.useDelimiter(" ");
        String name = "";
        if (scan.hasNext()) {
            scan.next(); // read first word before space
            name = scan.nextLine(); // read rest of the line
        }
        scan.close();
        System.out.println("SCANNER " + name);

        ///// Stringbuilder /////
        List<String> strings = new ArrayList<>();
        strings.add("Apple");
        strings.add("123");
        strings.add("banana");
        strings.add("456");

        // Convert the ArrayList to a single string separated by spaces
        StringBuilder sb = new StringBuilder();
        for (String s : strings) {
            sb.append(s).append(" ");
        }
        String inputString = sb.toString();
    }

    ///////// Array to List ////////

    String[] array1 = { "apple", "banana", "orange" };
    List<String> list = Arrays.asList(array1);

    List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

    public void processList(List<String> list) {
        ///

    }

    String[] array = { "apple", "banana", "orange" };
    // processList(Arrays.asList(array));







}
