package sg.edu.nus.iss.baccarat.server;

import java.util.List;

public class CardValueCounter {
    private int playerCardValue;
    private int bankerCardValue;

    public CardValueCounter() {
        this.playerCardValue = 0;
        this.bankerCardValue = 0;
    }

    public int calculatePlayerCards(List<Double> playerDeck) {
        Double result = 0.0;
        for (Double card : playerDeck) {
            result += card;
            playerCardValue = (int) Math.floor(result);
        }
        if (playerCardValue > 9 && playerCardValue < 20) {
            playerCardValue -= 10;
        } else if (playerCardValue > 19) {
            playerCardValue -= 20;
        }
        System.out.println("Player cards value: " + playerCardValue);
        return playerCardValue;
    }

    public int calculateBankerCards(List<Double> bankerDeck) {
        Double result = 0.0;
        for (Double card : bankerDeck) {
            result += card;
            bankerCardValue = (int) Math.floor(result);
        }
        if (bankerCardValue > 9 && bankerCardValue < 20) {
            bankerCardValue -= 10;
        } else if (bankerCardValue > 19) {
            bankerCardValue -= 20;
        }
        System.out.println("Banker cards value: " + bankerCardValue);
        return bankerCardValue;
    }

    public int calculatePlayerFinal(int player2CardsValue, double playerThirdCard) {
        int playerThirdCardValue = (int) Math.floor(playerThirdCard);
        int playerAddAll = player2CardsValue + playerThirdCardValue;
        int playerCardValue = this.playerCardValue;
        if (playerAddAll > 9) {
            playerCardValue = playerAddAll - 10;
        }
        System.out.println("Player final card value: " + playerCardValue);
        return playerCardValue;
    }

    public int calculateBankerFinal(int banker2CardsValue, double bankerThirdCard) {
        int bankerThirdCardValue = (int) Math.floor(bankerThirdCard);
        int bankerAddAll = banker2CardsValue + bankerThirdCardValue;
        int bankerCardValue = this.bankerCardValue;
        if (bankerAddAll > 9) {
            bankerCardValue = bankerAddAll - 10;
        }
        System.out.println("Banker final card value: " + bankerCardValue);
        return bankerCardValue;
    }
}
