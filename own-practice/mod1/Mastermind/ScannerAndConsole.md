```
Console cons = System.console();
String input = "";
input = cons.readLine("Write something: ");
input = input.toLowerCase();
```

```
Scanner scan = new Scanner(input.substring(4)); // begIndex
String stringVal = "";
while (scan.hasNext()) {
                    stringVal = scan.next();
                    cartItems.add(stringVal);
                }
```


```
String phraseTask = console.readLine("What do you want to do?" );
        Scanner scanPhrase = new Scanner(phraseTask);
        String day = scanPhrase.next();
        String description = scanPhrase.nextLine();

        System.out.println("Day " + day);
        System.out.println("Description " + description);

```