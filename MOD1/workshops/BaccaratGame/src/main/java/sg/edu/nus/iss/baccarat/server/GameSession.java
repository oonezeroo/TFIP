package sg.edu.nus.iss.baccarat.server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameSession {
    private int playerFinalValue;
    private int bankerFinalValue;
    private String winner;
    private CardDeck carddeck;
    private CardValueCounter cardValueCounter;
    private List<Double> playerDeck;
    private List<Double> bankerDeck;
    private String playerResult;
    private String bankerResult;

    public GameSession() {
        this.playerDeck = new ArrayList<>();
        this.bankerDeck = new ArrayList<>();
        this.playerFinalValue = 0;
        this.bankerFinalValue = 0;
        this.winner = "";
        this.carddeck = new CardDeck();
        this.cardValueCounter = new CardValueCounter();
        this.playerResult = "";
        this.bankerResult = "";
    }

    public int getPlayerFinalValue() {
        return this.playerFinalValue;
    }

    public int getBankerFinalValue() {
        return this.bankerFinalValue;
    }

    public String getWinner() {
        return this.winner;
    }

    // get shuffled card from DB
    public void retrieveDeckfromDB() throws IOException {
        carddeck.getDeckFromDB();
        System.out.println("retrieved deck from DB");
    }

    public String sessionStart() throws IOException {
        String drawOpenAllCards = drawAndShow2Cards();
        String determineWinner = winnerRevealed();
        String sessionResult = drawOpenAllCards.concat("\n")
                .concat(determineWinner);
        System.out.println(sessionResult);
        return sessionResult;
    }

    // draw initial cards
    public String drawAndShow2Cards() {
        playerDeck = carddeck.drawTwoPlayerCards();
        bankerDeck = carddeck.drawTwoBankerCards();

        int player2cardsValue = cardValueCounter.calculatePlayerCards(playerDeck);
        int banker2cardsValue = cardValueCounter.calculateBankerCards(bankerDeck);

        if (player2cardsValue <= 5) {
            double playerThirdcard = carddeck.drawOnePlayerCard();
            playerDeck.add(playerThirdcard);
            String openPlayerDeck = "Player's cards: " + playerDeck.toString();
            playerFinalValue = cardValueCounter.calculatePlayerFinal(player2cardsValue, playerThirdcard);
            String playerFinal = " Player got " + playerFinalValue;
            playerResult = openPlayerDeck + playerFinal;

        } else {
            playerFinalValue = player2cardsValue;
            String openPlayerDeck = "Player's cards: " + playerDeck.toString();
            String playerFinal = " Player got " + playerFinalValue;
            playerResult = openPlayerDeck + playerFinal;
        }

        if (banker2cardsValue <= 5) {
            double bankerThirdcard = carddeck.drawOneBankerCard();
            bankerDeck.add(bankerThirdcard);
            String openBankerDeck = "Banker's cards: " + bankerDeck.toString();
            bankerFinalValue = cardValueCounter.calculateBankerFinal(banker2cardsValue, bankerThirdcard);
            String bankerFinal = " Banker got " + bankerFinalValue;
            bankerResult = openBankerDeck + bankerFinal;

        } else {
            bankerFinalValue = banker2cardsValue;
            String openBankerDeck = "Banker's cards: " + bankerDeck.toString();
            String bankerFinal = " Banker got " + bankerFinalValue;
            bankerResult = openBankerDeck + bankerFinal;
        }
        return playerResult + "\n" + bankerResult;
    }

    // determine winner
    public String winnerRevealed() {
        if (bankerFinalValue > playerFinalValue) {
            winner = "Banker";
        } else if (playerFinalValue > bankerFinalValue) {
            winner = "Player";
        } else {
            winner = "Tie";
        }
        String winnerMsg = ("Bet result/winner: ").concat(winner);
        System.out.println("Leftover deck: " + carddeck.getDeck().toString());
        return winnerMsg;
    }

    public void clearPlayerBankDeck() {
        this.playerDeck.clear();
        this.bankerDeck.clear();
        System.out.println("player clear deck: " + playerDeck.toString());
        System.out.println("banker clear deck: " + bankerDeck.toString());
    }

}