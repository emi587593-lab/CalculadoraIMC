module com.miempresa.imc {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.miempresa.imc to javafx.fxml;
    exports com.miempresa.imc;
}
