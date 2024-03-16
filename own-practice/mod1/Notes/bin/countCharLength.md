String str = "Hello, world!";
char targetChar = 'o';
long count = str.chars().filter(ch -> ch == targetChar).count();

System.out.println("Number of occurrences of '" + targetChar + "': " + count);
