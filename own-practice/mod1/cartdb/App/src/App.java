import java.io.Console;

public class App {
    private static  String defaultdb = "database";



    public static void main(String[] args) throws Exception {
    
        if (args.length > 0) {
            App.defaultdb = args[0];
        }
        System.out.println(("Database is ").concat(defaultdb));
        CartDB cartDB = new CartDB(defaultdb);
        Session session = new Session(cartDB);
        session.start();
        
        

    }
}
