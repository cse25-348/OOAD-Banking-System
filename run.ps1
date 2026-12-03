javac --module-path "C:\javafx-sdk-26\lib" --add-modules javafx.controls,javafx.fxml -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object FullName)
Copy-Item src\bank\view\*.fxml out\bank\view\ -Force
java --module-path "C:\javafx-sdk-26\lib" --add-modules javafx.controls,javafx.fxml -cp "out;lib\h2-2.2.224.jar" bank.view.App
