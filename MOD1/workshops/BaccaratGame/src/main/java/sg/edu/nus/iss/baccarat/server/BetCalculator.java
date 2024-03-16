package sg.edu.nus.iss.baccarat.server;

import java.io.IOException;

public class BetCalculator {
    private UsersDb usersDb;
    private GameSession gameSession;
    private BaccaratEngine baccaratEngine;
    private String dealOn;
    private String dealAmount;
    private String username;
    private String userInfo;
    private int updatedAccountBalance;
    private int accountBalance;

    public BetCalculator(GameSession gameSession, UsersDb usersDb, String dealOn, String username, String dealAmount) {
        this.usersDb = usersDb;
        this.gameSession = gameSession;
        this.dealOn = dealOn;
        this.dealAmount = dealAmount;
        this.username = username;
        this.userInfo = userInfo;
        this.updatedAccountBalance = 0;
        this.accountBalance = 0;
    }

    public int getUpdatedAccountBalance() {
        return this.updatedAccountBalance;
    }

    public int getAccountBalance() {
        return this.accountBalance;
    }

    public int calculateAndUpdateBalance() throws IOException {
        String gamerWinner = gameSession.getWinner();
        System.out.println("game winner: " + gamerWinner);
        int bankerWinningValue = gameSession.getBankerFinalValue();
        System.out.println("bankerwinvalue:" + bankerWinningValue);
        // String dealOn = baccaratEngine.getDealOn();
        int betAmount = Integer.parseInt(dealAmount);
        System.out.println("bet amount: " + betAmount);
        System.out.println("Deal On: " + dealOn);
        String userInfo = usersDb.getUserInfo();
        accountBalance = Integer.parseInt(userInfo.trim()) - betAmount;
        System.out.println("account bal: " + accountBalance);

        if ("Banker".equals(gamerWinner) && bankerWinningValue == 6 && "banker".equals(dealOn)) {
            updatedAccountBalance = accountBalance + ((betAmount / 2) * 3);

        } else if ("Banker".equals(gamerWinner) && "banker".equals(dealOn)) {
            updatedAccountBalance = accountBalance + (betAmount * 2);

        } else if ("Player".equals(gamerWinner) && "player".equals(dealOn)) {
            updatedAccountBalance = accountBalance + (betAmount * 2);

        } else if ("Tie".equals(gamerWinner)) {
            updatedAccountBalance = accountBalance;

        } else {
            updatedAccountBalance = accountBalance;
        }

        usersDb.writeUpdatedBalanceToFile(username, String.valueOf(updatedAccountBalance));
        return updatedAccountBalance;
    }

}