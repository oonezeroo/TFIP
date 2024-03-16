import java.io.Console;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        // print welcome to shopping cart
        System.out.println("Welcome to your shopping cart");
        // create a console to read command
        Console cons = System.console();
        // create a string array to store command and item name
        String input = "";
         // create an empty shopping cart arraylist
        ArrayList<String> cart = new ArrayList<>();

        while (true) {
            input = cons.readLine("> ").toLowerCase();
            String[] command = input.split(" ");
            String operation = command[0];
            String[] itemsOrNum = new String[0];
            if (command.length > 1) {
                itemsOrNum = command[1].split(",");
            }

            // use switch case to execute command
            switch (operation) {
                case "list": // list all items in shopping cart if it's not empty, list them with num bullets
                    if (cart.size() == 0) {
                        System.out.println("Cart is empty. Please add something.");
                    } else {
                        for (int i = 0; i < cart.size(); i++) {
                            System.out.println((i + 1) + ". " + cart.get(i));
                        }
                    }
                    break;
                case "add": // add items separted by comma to shopping cart arraylist, disallow adding of
                    for (String item : itemsOrNum) {
                        if (cart.contains(item)) {
                            System.out.println("Item already in cart");
                        } else {
                            cart.add(item);

                        }
                        System.out.println("item(s) added");

                    }
                    break;
                case "delete": // delete item from shopping cart arraylist, incorrect displat err
                    try {
                        int indexOfItem = Integer.parseInt(itemsOrNum[0]);
                        cart.remove(indexOfItem - 1);
                    } catch (NumberFormatException | IndexOutOfBoundsException e) {
                        System.out.println("incorrect index number format");
                    }
                    break;
                case "exit": // end the loop
                    System.out.println("bye!");
                    return;
                default:
                    System.err.println("invalid command");
                    break;
            }
        }

    }
}
