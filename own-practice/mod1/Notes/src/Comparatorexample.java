import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Comparatorexample {
    

public static void main(String[] args) {
        List<Person> people = Arrays.asList(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Charlie", 35)
        );

        // Define a comparator to sort Person objects by age
        Comparator<Person> ageComparator = Comparator.comparingInt(Person::getAge);

        // Sort the list using the age comparator
        Collections.sort(people, ageComparator);

        // Print the sorted list
        System.out.println("Sorted people (by age): " + people);
    }



}
