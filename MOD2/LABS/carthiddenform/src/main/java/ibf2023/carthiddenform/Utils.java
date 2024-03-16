package ibf2023.carthiddenform;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

import ibf2023.carthiddenform.models.Item;

public class Utils {
    

    public List<Item> desetialize(String cartString){
        if (cartString.trim().length() <= 0)
        return new LinkedList<>();
        List<String> list = Arrays.asList(cartString.split(","));

        List<Item> itemList = list.stream().map(Item::toItem).toList();
        return new LinkedList<>(itemList);
    }
}
