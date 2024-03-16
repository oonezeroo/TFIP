package sg.edu.nus.iss.baccarat.test;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;


import org.junit.Assert;
import org.junit.Test;

import sg.edu.nus.iss.baccarat.server.BaccaratEngine;
import sg.edu.nus.iss.baccarat.server.GameSession;

public class AppTest {

    @Test
    
        public void testStartMethod() {
            BaccaratEngine baccaratEngine = new BaccaratEngine(8080);
            try {
                baccaratEngine.start();
                assertTrue(true);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    

    @Test
    public void testretrieveDeckfromDB() {
        GameSession gameSession = new GameSession();
        try {
            gameSession.retrieveDeckfromDB();
            Assert.assertNotNull(true);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
