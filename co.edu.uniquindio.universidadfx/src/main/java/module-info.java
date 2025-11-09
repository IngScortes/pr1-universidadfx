module co.edu.uniquindio.universidad.universidadapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.universidad.universidadapp to javafx.fxml;
    exports co.edu.uniquindio.universidad.universidadapp;
}