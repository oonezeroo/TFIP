package ibf2023.paf.day25.services;

import org.json.JSONObject;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

@Service
public class MessageSubscriber implements MessageListener {

   @Override
   public void onMessage(Message message, @Nullable byte[] pattern) {

      String jsonString = new String(message.getBody());
      JSONObject jsonObject = new JSONObject(jsonString);
      System.out.printf(">>>> message: %s\n", jsonObject.toString());
      
   }
   
}
