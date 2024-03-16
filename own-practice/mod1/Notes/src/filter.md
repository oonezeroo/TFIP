import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Person {
    private String name;
    private int age;
    private String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Person> persons = Arrays.asList(
            new Person("Alice", 25, "Female"),
            new Person("Bob", 30, "Male"),
            new Person("Charlie", 17, "Male"),
            new Person("Diana", 20, "Female")
        );

        // Filter persons who are female and adults
        List<Person> filteredPersons = persons.stream()
            .filter(p -> p.getGender().equals("Female") && p.getAge() >= 18)
            .collect(Collectors.toList());

        // Print filtered persons
        System.out.println("Female adults:");
        for (Person person : filteredPersons) {
            System.out.println(person.getName() + " - " + person.getAge());
        }
    }
}










example 2222


import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Apple iPhone 13", 999.99),
            new Product("Samsung Galaxy S21", 899.99),
            new Product("Google Pixel 6", 699.99),
            new Product("Apple iPad Pro", 1099.99)
        );

        // Filter products whose names contain "Apple"
        List<Product> filteredProducts = products.stream()
            .filter(p -> p.getName().contains("Apple"))
            .collect(Collectors.toList());

        // Print filtered products
        System.out.println("Products containing 'Apple' in their name:");
        for (Product product : filteredProducts) {
            System.out.println(product.getName() + " - $" + product.getPrice());
        }
    }
}
