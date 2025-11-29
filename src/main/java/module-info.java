module com.smartcity.smartcitysimulator {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.smartcity.smartcitysimulator to javafx.fxml;
    exports com.smartcity.smartcitysimulator;
}