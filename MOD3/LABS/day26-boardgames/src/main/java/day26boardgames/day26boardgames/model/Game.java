package day26boardgames.day26boardgames.model;

import org.bson.Document;

import day26boardgames.day26boardgames.Util.Util;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Game {
    private Integer gid;
    private String name;

    public Game toGame(Document doc){
        Game g = new Game();
        g.setGid(doc.getInteger(Util.GAME_ID));
        g.setName(doc.getString(Util.GAME_NAME));
        return g;
    }
}
