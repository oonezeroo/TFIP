import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collection;
import java.util.Comparator;
import java.util.stream.Collectors;


public class App {
    public static void main(String[] args) throws Exception {
        List<Person> persons = new ArrayList<>();

        persons.addAll(Arrays.asList(
            new Person("Ali", "Kay", 19.00),
            new Person("Cici", "Ong", 20.00),
            new Person("Paul", "Soh", 18.00),
            new Person("NOla", "Yap", 23.00)
         ));

     // Collections.sort(persons,
        // Comparator.comparing(Person::getFirstName).reversed());
        // for (Person p: persons) {
        //     System.out.println(p.toString());
        // }
        // pass in the list and comparator
        List<Person> sortedPersons = persons.stream()
                .sorted(Comparator.comparing(Person::getFname, Comparator.reverseOrder()))
                .collect(Collectors.toList());

        for (Person p : sortedPersons) {
            System.out.println(p.toString());
        }
    }
}
