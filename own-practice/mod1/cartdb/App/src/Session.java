import java.io.Console;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Session {
    private CartDB database;
    private ShoppingCart currentCart;

    
    public Session(CartDB database) {
        this.database = database;
    }


    public void start() {

        Console cons = System.console();
        boolean active = true;
        List<String> cartItems = new ArrayList<>();

        while (active) {
            String input = cons.readLine("> ").toLowerCase();
            String[] command = input.split("\\s+");

            switch (command[0]) {
                case "list":
                    try {
                        currentCart = database.load(currentCart.getUsername());
                        printAllItems(currentCart.getContent());
                    } catch (IOException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                    break;

                case "add":
                    for (int index = 1; index < command.length; index++) {
                        try {
                            currentCart.add(command[index]);
                        } catch (NullPointerException e) {
                            // TODO: handle exception
                            System.out.println("pls login 1st");
                            
                        }
                    }
                    break;
                case "delete":
                    int itemIndex = Integer.parseInt(command[1]);
                    try {
                        currentCart.delete(itemIndex-1);
                    } catch (IndexOutOfBoundsException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                        System.out.println("pls insert correct number");
                    }
                    break;

                case "save":
                    try {
                        database.save(currentCart);
                    } catch (IOException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }
                    break;
                case "login":
                if (command.length < 3){
                    currentCart = new ShoppingCart(command[1]);
                } else {
                    System.out.println("pls use name without space");
                }
                    
                    break;
                case "user":
                    List<String> users = database.listUsers();
                    for (String user : users) {
                        System.out.println(user);
                    }
                    break;
                case "exit":
                    System.out.println("Bye");
                    active = false;
                    break;
                default:
                    System.err.println("Invalid input. Please try again.");
                    break;
            }

        }

    }


    public void printAllItems(List<String> items){
        if(items.size() == 0) {
            System.out.println("no items in cart");
        } else {
            for (String item : items){
                System.out.printf("%d %s\n", (items.indexOf(items) +1 ) , item);
            }
        }
    }
}
