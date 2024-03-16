package sg.edu.nus.iss.baccarat.server;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class WinnerHistory {
    private GameSession gameSession;
    private static final String defaultDBfolder = "database";
    private File dataBaseFolder;

    private List<String> winnerList;

    public WinnerHistory(GameSession gameSession) {
        this.gameSession = gameSession;
        this.dataBaseFolder = new File(defaultDBfolder);

        this.winnerList = new ArrayList<>();
    }

    public List<String> collateWinners() {
        String winner = gameSession.getWinner();
        System.out.println("record winner" + gameSession.getWinner());
        winnerList.add(winner);
        return winnerList;
    }

    public void writeWinnersToCSV() throws IOException {
        String usersDBFilename = "game_history.csv";
        String savedLocation = dataBaseFolder.getPath() + File.separator + usersDBFilename;

        File winHistoryCSV = new File(savedLocation);
        if (winHistoryCSV.exists()) {
            try {
                FileWriter writer = new FileWriter(savedLocation);
                int count = 0;
                for (String data : winnerList) {
                    writer.append(data);
                    count++;
                    if (count % 6 == 0) {
                        writer.append("\n");
                    } else {
                        writer.append(",");
                    }
                }
                System.out.println(winnerList.toString());
                System.out.println("recorded to csv");
                writer.flush();
                writer.close();

            } catch (IOException e) {
                e.printStackTrace();
            }

        } else {
            System.out.println("User database file does not exist: " + savedLocation);
        }
    }

}
