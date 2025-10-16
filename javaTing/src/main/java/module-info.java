module com.example.javating {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;


    opens com.example.javating to javafx.fxml, com.google.gson;
    exports com.example.javating;
}