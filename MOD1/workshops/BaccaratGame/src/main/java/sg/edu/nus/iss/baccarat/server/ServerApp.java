package sg.edu.nus.iss.baccarat.server;

import java.io.IOException;

public class ServerApp {

    public static void main(String[] args) throws IOException {

        System.out.println("ServerApp.main()");
        System.out.println(args.length);
        if (args.length > 0) {
            // first argument should be the port number for the server program
            int serverPort = Integer.parseInt(args[0]);
            System.out.println(serverPort);

            // second argument should be the no of decks of cards for the server program
            String noOfDecksOfCards = args[1];
            System.out.println(noOfDecksOfCards);

            // gernerate cards
            CardsGenerator createCardDecks = new CardsGenerator(Integer.parseInt(noOfDecksOfCards));
            createCardDecks.generateShuffledCardDecks();

            // write cards to card.db
            CardsDb cardsDb = new CardsDb("database");
            cardsDb.writeCardsToDB(createCardDecks);
            System.out.println("generate cards and saved to db!\n");

            // start sever via baccaratengine
            BaccaratEngine baccaratEngine = new BaccaratEngine(serverPort);
            baccaratEngine.start();
        }

    }
}
