module com.example.fx_udalosti {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fx_udalosti to javafx.fxml;
    exports com.example.fx_udalosti;
}