package sg.edu.nus.iss;

public class App {
    // Task 1 database attribute
    private static String defaultdb = "db"; // name of storage folder

    public static void main(String[] args) {
        System.out.println(args.length);
        if (args.length > 0) {
            App.defaultdb = args[0]; // defaultdb is static belonging to App class
        }
        System.out.println(defaultdb);

        ShoppingCartDB db = new ShoppingCartDB(defaultdb); // create shopping db instance, param used because depends on default db
        Session session = new Session(db); // create shopping session, depend on the shopping cart db to store data
        session.start();
    }
}
