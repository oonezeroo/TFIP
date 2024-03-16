package sg.edu.nus.iss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface FuncInterface {
    // An abstract function
    void abstractFun(int x);

    // A non-abstract (or default) function
    default void normalFun() {
        System.out.println("Hello");
    }
}

public class App {
    public static void main(String[] args) {
        FuncInterface fOb = (int x) -> System.out.println(2 * x);
        fOb.abstractFun(5);
        

        List<String> list = new ArrayList<String>();
        List<String> evenLength = new LinkedList<String>();
        list.add("greek1");
        list.add("greek2");
        list.add("greek3");
        list.add("greek4");
        list.add("greek5");
        list.add("greek6");
        list.add("greek2");
        list.add("yes");

        // check odd
        // for (String w : list){
        // System.out.println(w.length() & 1);
        // if (0== (w.length() & 1)){
        // evenLength.add(w);
        // }
        // }

        // // check even
        // for (String w : list) {
        // System.out.println(w.length() % 2);
        // if (0 == (w.length()%2)){
        // evenLength.add(w);
        // }
        // }

        // use lambda
        List<String> evenStrings = list.stream()
                .filter(w -> 0 == (w.length() % 2))
                .map(String::toUpperCase)
                .collect(Collectors.toList()); // terminal operation

        System.out.println("even CAP: " + evenStrings);

        List<String> uniqueResult = list.stream()
                .flatMap(line -> Stream.of(line.split("\\s+"))) // converts a stream of strings into a stream of words
                .map(String::trim) //removes leading and trailing whitespace from each word
                .map(String::toLowerCase)
                .distinct() //removes duplicate words from the stream
                .peek(a -> System.out.println(a)) //prints each word in the stream without modification
                .sorted((w0, w1) -> myOwnComparator(w0, w1)) // min 2 param | sorted fixate a method(function) inside //
                                                             // '-' is sort by unique ascending
                .collect(Collectors.toList());
        System.out.println(">>>>>" + uniqueResult);




        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        int result = numbers.stream()
                            .reduce(10, (subtotal, element) -> subtotal + element); //  subtotal is initial value of 10, element is the list of no.
        // data structure we using
        System.out.println(result); // 21+10 = 31 
    }

        // pass in comparables to intermediate ops
        private static int myOwnComparator(String w0, String w1) {
            System.out.println("diff is " + (w0.length() - w1.length())); // prints length difference
            System.out.println(w0); 
            System.out.println(w1);
            return w0.length() - w1.length();
        }
    }
    // for (int x = 0; x < numbers.size(); x++){
    // if (0 == (numbers.get(x) % 2)){
    // sort(numbers[x], numbers[x+1]);
    // }
    // System.out.println(numbers.get(x));
    // alist.add(numbers[x]); // this is the collector
    // }

    // class a
    // private int x;
    // private int y;
    // a (int x , int y){
    // };

    // boolean sorted(int x , int y){
    // return x > y;
    // }

    // [1,2,3,4,5,6]
    // w0 = 1
    // w1 = 2

    // w0 = 3
    // w1 = 4
    // sorted(w0(required), w1(required, w2(optional)...))

    // class a
    // w3
    // w4
    // public a (w0, w1)
    // set w3
    // set w4
    // a x(w0, w1)
    // x.set3
    // x.set4

