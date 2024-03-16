import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class patternmatch {
    public static void main(String[] args) {

        /// find spec word
        String text = "This is a sample text with the word 'specific' in it.";
        String wordToFind = "specific";

        Pattern pattern = Pattern.compile("\\b" + Pattern.quote(wordToFind) + "\\b");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            System.out.println("Found match at index " + matcher.start()); //start index of the last match
        }

        // Found match at index 33  





        // find digit
        Pattern patternn = Pattern.compile("\\d+"); // Matches one or more digits
Matcher matcherr = pattern.matcher("123 hello 456 world 1 w 2 3 sdf 5");
while (matcher.find()) {
    System.out.println("Found match: " + matcher.group()); //actual substring that was matched by the pattern during the last call to find()
}
// Found match: 123
// Found match: 456
// Found match: 1
// Found match: 2
// Found match: 3
// Found match: 5
    }
}
