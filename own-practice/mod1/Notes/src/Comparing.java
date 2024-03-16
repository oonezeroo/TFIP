import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparing {
     public static void main(String[] args) {

          /////////// COMPARATOR ///////////////

          // It declares two methods: compare(T obj1, T obj2) and equals(Object obj).
          // The compare() method compares two objects of the same type and returns an
          // integer value indicating their relative order.
          // The equals() method checks if the specified object is equal to this
          // comparator.

          // Create a list of strings
          List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");
          // Define a Comparator to sort strings in reverse order
          Comparator<String> reverseComparator = (str1, str2) -> str2.compareTo(str1);
          // Sort the list using the reverse comparator
          Collections.sort(names, reverseComparator);
          // Print the sorted list
          System.out.println("Sorted names (reverse order): " + names);





          //////// number exmaple

          // Create a list of integers
          List<Integer> numbers = Arrays.asList(5, 2, 8, 3, 1);
          // Define a Comparator to sort integers in ascending order
          Comparator<Integer> ascendingComparator = Comparator.naturalOrder();
          // Sort the list using the ascending comparator
          Collections.sort(numbers, ascendingComparator);
          // Print the sorted list
          System.out.println("Sorted numbers (ascending order): " + numbers);
          // Define a Comparator to sort integers in descending order
          Comparator<Integer> descendingComparator = Comparator.reverseOrder();
          // Sort the list using the descending comparator
          Collections.sort(numbers, descendingComparator);
          // Print the sorted list
          System.out.println("Sorted numbers (descending order): " + numbers);

          List<Integer> numberss = new ArrayList<>();
          // Add numbers to the list
          Collections.sort(numberss, Comparator.reverseOrder());




          
          //// compare length of string

          Comparator<String> lengthComparator = Comparator.comparingInt(String::length);
          List<String> strings = new ArrayList<>();
          // Add strings to the list
          strings.add("huh");
          strings.add("what");
          strings.add("lah");
          Collections.sort(strings, lengthComparator);
          System.out.println(strings);

     }

}
