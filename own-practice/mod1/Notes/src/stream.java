import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class stream {
    public static void main() {

        ////// filter
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);

        //// foreach

        List<String> words = Arrays.asList("Hello", "World", "Java");
        words.stream()
                .forEach(System.out::println); // Print each word

        ////// distinct
        List<Integer> number = Arrays.asList(1, 2, 2, 3, 3, 4, 5, 5);
        List<Integer> distinctNumbers = number.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Distinct numbers: " + distinctNumbers);

        ///// reduce

        List<Integer> numberr = Arrays.asList(1, 2, 3, 4, 5);
        int sum = numberr.stream()
                .reduce(0, Integer::sum);
        System.out.println("Sum of numbers: " + sum);

        /////// sorted
        List<Integer> numberss = Arrays.asList(5, 2, 8, 1, 3);
        List<Integer> sortedNumbers = numberss.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted numbers: " + sortedNumbers);

        ///// map

        List<String> wordss = Arrays.asList("apple", "banana", "cherry");

        // Example 1: Convert each word to uppercase
        List<String> upperCaseWords = wordss.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("Uppercase words: " + upperCaseWords);

        // Example 2: Convert each word to its length
        List<Integer> wordLengths = wordss.stream()
                .map(String::length)
                .collect(Collectors.toList());
        System.out.println("Word lengths: " + wordLengths);

        ///////// flatten list

        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5, 6),
                Arrays.asList(7, 8, 9));

        // Example: Flatten the nested list into a single list
        List<Integer> flattenedList = nestedList.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("Flattened list: " + flattenedList);

        /// filter words less than 5
        List<String> wordsss = Arrays.asList("apple", "banana", "cherry", "pear", "orange");
        List<String> filteredWords = wordsss.stream()
                .filter(word -> word.length() > 5)
                .collect(Collectors.toList());
        System.out.println("Words with length greater than 5: " + filteredWords);

        ///// Find unique characters
        List<String> wordsa = Arrays.asList("apple", "banana", "cherry");
        Set<Character> uniqueCharacters = wordsa.stream()
                .flatMap(word -> word.chars().mapToObj(c -> (char) c))
                .collect(Collectors.toSet());
        System.out.println("Unique characters: " + uniqueCharacters);

        ////// reduce to cat
        List<String> wordse = Arrays.asList("apple", "banana", "cherry");
        String concatenatedString = wordse.stream()
                .reduce("", (str1, str2) -> str1 + str2);
        System.out.println("Concatenated string: " + concatenatedString);

    }
}
