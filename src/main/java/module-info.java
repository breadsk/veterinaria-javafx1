module com.tareas.veterinaria1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.tareas.veterinaria1 to javafx.fxml;
    exports com.tareas.veterinaria1;


}