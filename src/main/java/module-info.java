module tsiupackages.bankmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires jdk.compiler;


    opens tsiupackages.bankmanagementsystem to javafx.fxml;
    exports tsiupackages.bankmanagementsystem;
}