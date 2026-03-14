module lk.pearlco.boatreservation {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;
    requires jasperreports;
//    requires lk.pearlco.boatreservation;


    opens lk.pearlco.boatreservation to javafx.fxml, javafx.graphics;
    exports lk.pearlco.boatreservation;


    opens lk.pearlco.boatreservation.controller to javafx.fxml;
    opens lk.pearlco.boatreservation.dto to javafx.base, javafx.fxml;
    opens lk.pearlco.boatreservation.view.tdm to javafx.base;



    //opens lk.pearlco.boatreservation.exception to javafx.fxml, javafx.graphics;
    opens lk.pearlco.boatreservation.db to javafx.fxml, javafx.graphics;
}