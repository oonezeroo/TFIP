### compiling and running in root file
javac -d classes  src/**/*.java    
java -cp classes fc.Server 12345 cookie_file.txt
java -cp classes fc.Client localhost:12345


### jar and classes dir must be in same dir

### run in classes folder
jar -c -v -f fortunecookie.jar -e fc.Server .
java -cp fortunecookie.jar fc.Server


### run in root folder
java -cp classes/fortunecookie.jar fc.Server