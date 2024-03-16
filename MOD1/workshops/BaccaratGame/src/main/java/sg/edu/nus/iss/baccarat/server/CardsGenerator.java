package sg.edu.nus.iss.baccarat.server;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CardsGenerator {

    private int numberOfDecks;
    List<Double> generatedCards;

    public CardsGenerator() {
    }

    public CardsGenerator(int numberOfDecks) {
        this.numberOfDecks = numberOfDecks;
        this.generatedCards = new ArrayList<>();
    }

    // generate new decks of shuffled cards ready for play
    public List<Double> generateShuffledCardDecks() {
        double[] cardType = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13 };
        double[] decimalValues = { 0.1, 0.2, 0.3, 0.4 };
        for (int sets = 0; sets < this.numberOfDecks; sets++) {
            for (int i = 0; i < cardType.length; i++) {
                for (int j = 0; j < decimalValues.length; j++) {
                    double card = cardType[i] + decimalValues[j];
                    generatedCards.add(card);
                    Collections.shuffle(generatedCards);
                }
            }
        }
        System.out.println(generatedCards.toString());
        return generatedCards;
    }

    // save the newly generated decks to DB
    public void saveCardsToDB(OutputStream os) throws IOException {
        OutputStreamWriter osWriter = new OutputStreamWriter(os);
        BufferedWriter bufferWriter = new BufferedWriter(osWriter);

        try {
            for (double card : generatedCards) {
                try {
                    bufferWriter.write(String.valueOf(card));
                    bufferWriter.newLine();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        } finally {
            try {
                osWriter.flush();
                bufferWriter.flush();
                osWriter.close();
                bufferWriter.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}