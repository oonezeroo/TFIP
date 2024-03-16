###
csv, html and js files are in database folder

### Compile command
javac -d classes src/main/**/*.java

### Run command
java -cp classes sg.edu.nus.iss.baccarat.server.ServerApp 12345 4

java -cp classes sg.edu.nus.iss.baccarat.client.ClientApp localhost:12345

### Compile test command
javac -cp lib/junit-platform-console-standalone-1.10.2.jar:classes -d classes src/test/AppTest.java

### Run test command
java -jar lib/junit-platform-console-standalone-1.10.2.jar --class-path classes --scan-class-path

