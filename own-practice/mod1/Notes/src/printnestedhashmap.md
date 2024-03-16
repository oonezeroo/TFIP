import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Create a nested HashMap
        Map<String, Map<String, Integer>> nestedMap = new HashMap<>();
        
        // Add some entries to the nested map
        Map<String, Integer> innerMap1 = new HashMap<>();
        innerMap1.put("Math", 90);
        innerMap1.put("Science", 85);
        nestedMap.put("Alice", innerMap1);
        
        Map<String, Integer> innerMap2 = new HashMap<>();
        innerMap2.put("Math", 75);
        innerMap2.put("Science", 80);
        nestedMap.put("Bob", innerMap2);

        // Print the nested map
        System.out.println("Nested HashMap:");
        for (Map.Entry<String, Map<String, Integer>> outerEntry : nestedMap.entrySet()) {
            String outerKey = outerEntry.getKey();
            Map<String, Integer> innerMap = outerEntry.getValue();
            System.out.println("Name: " + outerKey);
            for (Map.Entry<String, Integer> innerEntry : innerMap.entrySet()) {
                String innerKey = innerEntry.getKey();
                Integer innerValue = innerEntry.getValue();
                System.out.println("\t" + innerKey + " : " + innerValue);
            }
        }
    }
}


import java.util.*;

public class NestedHashMapExample {
    public static void main(String[] args) {
        // Create a nested HashMap
        HashMap<Integer, HashMap<String, String>> nestedMap = new HashMap<>();

        // Add some mappings to the nested HashMap
        HashMap<String, String> innerMap1 = new HashMap<>();
        innerMap1.put("A", "Apple");
        innerMap1.put("B", "Banana");
        nestedMap.put(1, innerMap1);

        HashMap<String, String> innerMap2 = new HashMap<>();
        innerMap2.put("C", "Cherry");
        innerMap2.put("D", "Date");
        nestedMap.put(2, innerMap2);

        // Create set view for the nested map
        Set<Map.Entry<Integer, HashMap<String, String>>> nestedEntrySet = nestedMap.entrySet();

        // Print the mappings in the set view
        for (Map.Entry<Integer, HashMap<String, String>> entry : nestedEntrySet) {
            Integer key = entry.getKey();
            HashMap<String, String> innerMap = entry.getValue();
            System.out.println("Outer Key: " + key);
            System.out.println("Inner Map: " + innerMap);
        }
    }
}








PRINT NON NESTED HASHMAP

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Create a HashMap
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 30);
        map.put("Bob", 25);
        map.put("Charlie", 35);

        // Print the HashMap
        System.out.println("HashMap:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
