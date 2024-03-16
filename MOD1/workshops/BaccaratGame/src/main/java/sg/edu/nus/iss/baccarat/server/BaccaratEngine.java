package sg.edu.nus.iss.baccarat.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

import sg.edu.nus.iss.baccarat.NetworkIO;

public class BaccaratEngine {
    // fields: port, userdb, networkio
    private int port;
    private UsersDb usersDb;
    private String username;
    private String betAmount;
    private String dealOn;
    private String accountBalance;
    private String resultAndBalance;
    private GameSession gameSession;
    private BetCalculator betCalculator;
    private WinnerHistory winnerHistory;
    private NetworkIO serverNetworkIO;

    // get the port number from serverapp arg
    public BaccaratEngine(int port) {
        this.port = port;
        this.usersDb = new UsersDb();
        this.username = username;
        this.betAmount = betAmount;
        this.dealOn = dealOn;
        this.gameSession = new GameSession();
        this.betCalculator = betCalculator;
        this.winnerHistory = new WinnerHistory(gameSession);
        this.serverNetworkIO = null;
        this.accountBalance = accountBalance;
        this.resultAndBalance = resultAndBalance;
    }

    public String getBetAmount() {
        return this.betAmount;
    }

    public String getUsername() {
        return this.username;
    }

    public String getDealOn() {
        return this.dealOn;
    }

    // start connection
    public void start() throws IOException {

        // connection
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("waiting for user login input...");

            Socket socket = serverSocket.accept();
            serverNetworkIO = new NetworkIO(socket);
            boolean stopEngine = false;

            while (!stopEngine) {
                // input from client
                String inputFromClient = serverNetworkIO.disRead(String.class);
                System.out.println("Received input from client: " + inputFromClient);
                String[] splitInput = inputFromClient.split(" ");
                System.out.println("Split input: " + Arrays.toString(splitInput));

                switch (splitInput[0]) {
                    case "login":
                        if (splitInput.length > 1) {
                            username = splitInput[1];
                            String userInfo = usersDb.retrieveUserInfo(username);
                            if (userInfo != null) {
                                String loginSuccess = ("Logined! You have ").concat(userInfo)
                                        .concat("in your account\nType \'Bet 20 or any amount\'\n");
                                serverNetworkIO.dosWrite(loginSuccess);
                                System.out.println("logined in as " + username);
                            } else {
                                serverNetworkIO
                                        .dosWrite(
                                                "No account found. Let me create new account for you now!\nType \'Bet 20 or any amount\'\n");
                                String dataToWrite = splitInput[2];
                                usersDb.writeUsersToDB(username, dataToWrite);
                            }
                        } else {
                            System.err.println("invalid or missing input");
                        }
                        gameSession.retrieveDeckfromDB();
                        break;
                    case "bet":
                        if (splitInput.length > 1) {
                            betAmount = splitInput[1];
                            try {
                                if (Integer.parseInt(betAmount) > Integer
                                        .parseInt(usersDb.retrieveUserInfo(username).trim())) {
                                    System.err.println("balance in sufficient");
                                    serverNetworkIO.dosWrite("insufficient");
                                } else
                                    System.out.printf("received bet amount %s from client. \n", betAmount);
                                serverNetworkIO.dosWrite("Deal on who?");
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid bet amount");
                                serverNetworkIO.dosWrite("Invalid input");
                            }

                        }
                        break;
                    case "deal":
                        if (splitInput.length > 1) {
                            dealOn = splitInput[1].toLowerCase();
                            if (!dealOn.equals("player") && !dealOn.equals("banker")) {
                                System.err.println("Invalid deal option: " + dealOn);
                                serverNetworkIO.dosWrite("Invalid input");
                            } else {
                                System.out.printf("Deal on %s", dealOn);
                                serverNetworkIO.dosWrite("Start game?");
                            }
                        }

                        break;
                    case "start":
                        String gameRound = gameSession.sessionStart();
                        System.out.println("Game Round: \n" + gameRound);
                        BetCalculator betCalculator = new BetCalculator(gameSession, usersDb, dealOn, username,
                                betAmount);
                        accountBalance = "Your latest account Balance: "
                                .concat(Integer.toString(betCalculator.calculateAndUpdateBalance()));
                        resultAndBalance = gameRound.concat("\n").concat(accountBalance);
                        serverNetworkIO.dosWrite(resultAndBalance);
                        gameSession.clearPlayerBankDeck();
                        winnerHistory.collateWinners();
                        break;
                    case "exit":
                        winnerHistory.writeWinnersToCSV();
                        stopEngine = true;
                        break;
                    default:
                        System.out.println("Invalid input");
                        serverNetworkIO.dosWrite("Invalid input");
                        break;
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {

            if (serverNetworkIO != null) {
                serverNetworkIO.close();
            }
        }
    }
}
