module com.example.zajace {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.zajace to javafx.fxml;
    exports com.example.zajace;
}