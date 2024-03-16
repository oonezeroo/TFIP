package FortuneCookie.test;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import fc.Cookie;

public class test {
    @Test
    public void testGetCookie(){
        Cookie cookie = new Cookie();
        try {
            String cookieName =
            cookie.getRandomCookie("/Users/jupitoria/Desktop/TFIP/tfip-personal-notes/fortunecookie-practice2/FortuneCookie/cookie_file.txt");
            assertNotNull(cookieName);
            
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
