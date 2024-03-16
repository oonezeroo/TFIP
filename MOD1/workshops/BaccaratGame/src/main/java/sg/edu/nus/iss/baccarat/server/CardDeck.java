package sg.edu.nus.iss.baccarat.server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// get saved cards from db
// give out cards

public class CardDeck {
    private List<Double> deck;
    private List<Double> playerDeck;
    private List<Double> bankerDeck;
    private double playerThirdCard;
    private double bankerThirdCard;

    public CardDeck() {
        this.deck = new ArrayList<>();
        this.bankerDeck = new ArrayList<>();
        this.playerDeck = new ArrayList<>();
        this.playerThirdCard = 0;
        this.bankerThirdCard = 0;
    }

    public List<Double> getDeck() {
        return this.deck;
    }

    // get ready to play deck from the db
    public List<Double> getDeckFromDB() throws IOException {
        CardsDb cardsDB = new CardsDb();
        String cardsFromDB = cardsDB.getCardsFromFile();
        String[] cards = cardsFromDB.split(" ");
        for (String card : cards) {
            double value = Double.parseDouble(card);
            deck.add(value);
        }
        System.out.println("Retrieved deck from card DB!!");
        System.out.println(deck + "\n\n");
        return deck;
    }

    // draw two cards from the deck
    public List<Double> drawTwoPlayerCards() {

        // need min 6 cards to play
        if (deck.size() >= 6) {
            playerDeck.add(deck.remove(0));
            playerDeck.add(deck.remove(0));
        }
        System.out.printf("Player deck: %s \n", playerDeck.toString());
        return playerDeck;
    }

    public List<Double> drawTwoBankerCards() {

        // need min 6 cards to play
        if (deck.size() >= 6) {
            bankerDeck.add(deck.remove(0));
            bankerDeck.add(deck.remove(0));
        }
        System.out.printf("Banker deck: %s \n", bankerDeck.toString());
        return bankerDeck;
    }

    // draw one more card
    public double drawOnePlayerCard() {
        // int playerThirdCardValue = 0;
        // need min 6 cards to play
        if (deck.size() >= 6) {
            playerThirdCard = deck.remove(0);
            System.out.println("Player's 3rd card: " + playerThirdCard);
            // playerThirdCardValue = (int)Math.floor(playerThirdCard);
            // System.out.println("Player's 3rd card in int: " + playerThirdCardValue);
        }
        return playerThirdCard;
    }

    public double drawOneBankerCard() {
        // int bankerThirdCardValue = 0;
        // need min 6 cards to play
        if (deck.size() >= 6) {
            bankerThirdCard = deck.remove(0);
            System.out.println("Banker's 3rd card: " + bankerThirdCard);
            // bankerThirdCardValue = (int)Math.floor(bankerThirdCard);
            // System.out.println("Banker's 3rd card in int: " + bankerThirdCardValue);
        }
        return bankerThirdCard;
    }

}
