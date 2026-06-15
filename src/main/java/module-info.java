module com.tareas.veterinaria1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.tareas.veterinaria1 to javafx.fxml;
    opens com.tareas.veterinaria1.controlador to javafx.fxml;

    opens com.tareas.veterinaria1.modelo to javafx.base;
    exports com.tareas.veterinaria1;
}