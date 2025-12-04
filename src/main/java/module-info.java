module com.example.gestion_stock_ordinateur {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gestion_stock_ordinateur to javafx.fxml;
    exports com.example.gestion_stock_ordinateur;
}