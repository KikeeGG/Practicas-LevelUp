module com.example.levelup {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.net.http;
    requires com.google.gson;

    opens com.example.levelup to javafx.fxml;
    opens com.example.levelup.model to javafx.base;

    exports com.example.levelup;
}