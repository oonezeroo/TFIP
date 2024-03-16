import java.io.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to your shopping cart");

        Console cons = System.console();
        String input = "";
        
        List<String> cartItems = new ArrayList<>();
        boolean stop = false;

        while (!stop) {

            input = cons.readLine("> ").toLowerCase();
            
            List<String> command = new ArrayList<>();

            // add
            command = Arrays.asList(input.split("\\s+"));

            List<String> added = new ArrayList<>();
            if (command.get(0).equals("add")) {
                for (int i = 1; i < command.size(); i++) {
                    if (!cartItems.contains(command.get(i))) {
                        cartItems.add(command.get(i));
                        added.add(command.get(i));
                    } else
                        System.err.println(command.get(i).concat(" already in cart"));
                }
                String joined = String.join(", ", added);
            System.out.println(joined.concat(" added"));
            }
            
            
            

            // list
            
            if (input.startsWith("list")) {
                for (int i = 0; i < cartItems.size(); i++) {
                    String index = Integer.toString(i + 1);
                    System.out.println(index + (". ") + cartItems.get(i));
                }
            }
            

            // delete
            if (input.startsWith("delete")) {
                Scanner scan = new Scanner(input.substring(7));
                while (scan.hasNext()) {
                    int index = Integer.parseInt(scan.nextLine());
                    System.out.println(index);
                    for (int i = 0; i < cartItems.size(); i++) {
                        if ((i + 1) == index) {
                            String deleted = cartItems.remove(i);
                            System.out.println(deleted.concat(" deleted"));
                        }
                    }
                }
                
            }

            if (input.equals("exit")){
                stop = true;
                System.out.println("Bye!");
            }





        

    }

}

}
