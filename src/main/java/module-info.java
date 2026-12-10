module com.vv.tarea11ddi {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.jdi;
    requires javafx.graphics;
    requires java.desktop;

    opens com.vv.tarea11ddi to javafx.fxml;
    exports com.vv.tarea11ddi;
}