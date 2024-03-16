```
compile:
javac --source-path src -d classes src/*
```
```
run:
java -cp classes App  
```

```
JAR in classes folder:
jar -c -v -f task01-calculator.jar -e App .
```

```
run in classes folder:
java -cp task01-calculator.jar App
```