module com.example.soleclipsado {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.soleclipsado to javafx.fxml;
    opens com.example.soleclipsado.controllers to javafx.fxml;

    exports com.example.soleclipsado;
    exports com.example.soleclipsado.models;
    opens com.example.soleclipsado.models to javafx.fxml;
}