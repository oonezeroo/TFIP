import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);

        // System.out.println("1st input");
        // int fn = scan.nextInt();

        // System.out.println("2dn input");
        // int  sn = scan.nextInt();

        // String bin = Integer.toOctalString(15);
        // int e = Integer.parseInt("7", 8);
        // System.out.println(Integer.toBinaryString(7));
       List<Integer> in = Arrays.asList(1, 2, 4, 5, 5);
       List<String> w = Arrays.asList("apple", "ORANGE", "pEAR", "aroma", "pomelo");
        
    //    List<String> low = w.stream().map(String::toLowerCase).toList();
        
        int sum = in.stream().filter(number -> number % 2 == 0).map(Integer::intValue).reduce(0, Integer::sum);
        List<Integer> uni = in.stream().distinct().toList(); 
        long st = w.stream().filter(s -> s.startsWith("a")).count();
        Integer max = in.stream().max(Integer::compare).orElse(null);
        Integer sec = in.stream().distinct().sorted((a,b) -> Integer.compare(b, a)).skip(1).findFirst().orElse(null);
   

        List<String> array = new ArrayList<>();
        array.add("apple");
        array.add("apple2");
        array.add("apple3");
        array.add(3,"apple4");
        array.set(1, "durian");
        // array.remove(2);
        Collections.sort(array);
        // Collections.shuffle(array);
        Collections.reverse(array);
        List <String> sublist = array.subList(0, 2);
        Collections.swap(array, 0, 2);
        System.out.println(sublist);
        System.out.println(array);
        ArrayList<String> c1 =  new ArrayList<>(array);
        c1. add("");
        // c1.clear();
        System.out.println(c1);
        c1.trimToSize();
        System.out.println(c1);

        System.out.println("========");

        Map<Integer, List<String>> hm = new HashMap<>();
        hm.put(1, new ArrayList<>());
        List<String> fruits = Arrays.asList("apple", "pear", "guava");
        hm.put(2, new ArrayList<>());
        List<String> fruits2 = Arrays.asList("fasda", "fsdar", "gfsdafda");

        hm.get(1).addAll(fruits);
        hm.get(2).addAll(fruits2);
        HashMap<Integer,String> hash_map= new HashMap<Integer,String>();  
  hash_map.put(1, "Red");
  hash_map.put(2, "Green");
  hash_map.put(3, "Black");
  hash_map.put(4, "White");
  hash_map.put(5, "Blue");
  HashMap<Integer,String> hmm = new HashMap<>();
hmm.putAll(hash_map);
hmm.clear();
if (hash_map.containsKey(5)){
    System.err.println("okay");
}
        
for (Map.Entry<Integer, List<String>> entry : hm.entrySet()){
    Integer key = entry.getKey();
    List<String> listt = entry.getValue();
    System.out.println(key + " " + listt);
}
System.err.println(hm.values()+ "values only");
System.err.println(hm.keySet()+ "keys only");

System.out.println(hm);

System.err.println("=======================");

Map<String, Integer> hashmap = new HashMap<>();
hashmap.put("kren", 1);


List<String> dataraw = new ArrayList<>();
dataraw.add("koko, koko@gmail.com, 999");
dataraw.add("momo, momo@gmail.com, 999");
dataraw.add("jojo, jojo@gmail.com, 999");

String oneperson = dataraw.stream().filter(d -> d.contains("jojo@gmail.com")).findFirst().orElse("");
System.out.println(oneperson);

    }


    
   


}
