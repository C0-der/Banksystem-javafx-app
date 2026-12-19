module com.packages {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jdk.compiler;


    opens com.packages to javafx.fxml;
    exports com.packages;
}