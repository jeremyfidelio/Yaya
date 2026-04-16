module org.example.ug9 {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.ug9 to javafx.fxml;
    exports org.example.ug9;
}

