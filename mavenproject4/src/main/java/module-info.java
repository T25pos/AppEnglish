module com.mavenproject4 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mavenproject4 to javafx.fxml;
    exports com.mavenproject4;
}
