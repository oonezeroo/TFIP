
import java.io.Console;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class App {

    public static Map<Integer, List<String>> pokemonStacks = new HashMap<>();

    public static void main(String[] args) throws Exception {

        // Run Your Code here
        String fileDirectory = args[0];

        FileService fileService = new FileService();
        List<String> csvContent = fileService.ReadCSV(fileDirectory);

        // nested list
        List<List<String>> stacks = new ArrayList<>();

        for (String oneStack : csvContent) {
            oneStack.split("\n");
            List<String> innerList = new ArrayList<>();
            for (String pokemon : oneStack.split(",")) {
                innerList.add(pokemon);
            }
            stacks.add(innerList);
        }

        for (int i = 0; i < stacks.size(); i++) {
            pokemonStacks.put(i + 1, stacks.get(i));
        }

        printHeader();
        boolean stop = false;

        while (!stop) {
            Console cons = System.console();
            String input = cons.readLine("Enter your selection > ");
            String pokemoninput = "";
            String stackinput = "";
            String filename = "";
            String nextFiveinput = "";

            switch (input) {
                case "1":
                    stackinput = cons.readLine("Display the list of unique Pokemon in stack (1-8)> ");
                    printUniquePokemonStack(Integer.parseInt(stackinput));
                    pressAnyKeyToContinue();
                    Scanner scanner = new Scanner(System.in);
                    scanner.nextLine();
                    printHeader();
                    break;

                case "2":
                    nextFiveinput = cons.readLine(
                            "Search for the next occurrence of 5 stars Pokemon in all stacks based onentered Pokemon > ");
                    printNext5StarsPokemon(nextFiveinput);
                    pressAnyKeyToContinue();
                    break;

                case "3":
                    pokemoninput = cons.readLine("Create new Pokemon stack and save (append) tocsv file >\n");
                    filename = cons.readLine("Enter filename to save > (e.g. path/filename.csv) > \n");
                    savePokemonStack(pokemoninput, filename);
                    pressAnyKeyToContinue();
                    break;

                case "4":
                    printPokemonCardCount();
                    pressAnyKeyToContinue();
                    break;
                case "q":
                    printExitMessage();
                    stop = true;
                    break;

                default:

                    break;
            }
        }

    }

    public static void clearConsole() throws IOException {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Task 1
    public static void pressAnyKeyToContinue() {
        // your code here
        System.out.println("Press any key to continue... \n");
    }

    // Task 1
    public static void printHeader() {

        // Task 1 - your code here
        System.out.println(
                "(1) View list of Pokemon in selected stack\n(2) Find next 5 stars Pokemon occurence\n(3) Create new pokemon stack and save (append) to csv file\n(4) Print distinct Pokemon and cards count\n(q) to exit program\n ");

    }

    // Task 1
    public static void printExitMessage() {

        // Task 1 - your code here
        System.out.println("\nBye!\n");
    }

    // Task 1
    public static void savePokemonStack(String pokemonStack, String filename) {

        // Task 1 - your code here
        FileService fileService = new FileService();
        try {
            fileService.writeAsCSV(pokemonStack, filename);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // Task 2
    public static void printUniquePokemonStack(Integer stack) {
        // Task 2 - your code here

        List<String> allPokemon = pokemonStacks.get(stack);
        List<String> distinctPokemon = allPokemon.stream().distinct().collect(Collectors.toList());
        for (int i = 0; i < distinctPokemon.size(); i++) {
            System.out.println("==> " + distinctPokemon.get(i) + "\n");
        }

    }

    // Task 2
    public static void printNext5StarsPokemon(String enteredPokemon) {
        // Task 2 - your code here

    
        for (Map.Entry<Integer, List<String>> entry : pokemonStacks.entrySet()){
            List<String> pokemons = entry.getValue();
            Integer setNumber = entry.getKey();
            if (!pokemons.contains(enteredPokemon)) {
                System.out.println("Set " + setNumber);
                System.out.println(enteredPokemon.concat(" not found in this set\n"));
            } else { 
                int enteredPokemonIndex = pokemons.indexOf(enteredPokemon);
                int fiveStarPokemonIndex = -1;
        
                
                for (int i = enteredPokemonIndex; i < pokemons.size(); i++) {
                    if (pokemons.get(i).startsWith("5*")) {
                        fiveStarPokemonIndex = i;
                        break;
                    }
                }
        
                if (fiveStarPokemonIndex != -1) {
                    
                    String firstFiveStarPokemon = pokemons.get(fiveStarPokemonIndex);
                    System.out.println("Set " + setNumber);
                    int numCardsBetween = fiveStarPokemonIndex - enteredPokemonIndex;
                    System.out.printf("%s >>>> %d cards to go.\n\n" ,  firstFiveStarPokemon , numCardsBetween);
                } else {
                    System.out.println("Set " + setNumber);
                    System.out.println("No 5-star Pokemon found subsequently in the stack\n\n");
                }
            }
        }
    }

    // Task 2
    public static void printPokemonCardCount() {
        // Task 2 - your code here

        Map<String, Integer> cardCounts = new HashMap<>();
        for (List<String> stack : pokemonStacks.values()) {
            for (String card : stack) {
                cardCounts.put(card, cardCounts.getOrDefault(card, 0) + 1); 
            }
        }

        List<Map.Entry<String, Integer>> sortedCards = new ArrayList<>(cardCounts.entrySet());
        sortedCards.sort((e1, e2) -> e2.getValue().compareTo(e1.getValue()));
        for (int i = 0; i < Math.min(10, sortedCards.size()); i++) {
            Map.Entry<String, Integer> entry = sortedCards.get(i);
            System.out.println("Pokemon " + (i+1) + ": " + entry.getKey() + ", Card Counts: " + entry.getValue());
        }

    }

}
