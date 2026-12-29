module com.javajambcoding {
    requires javafx.controls;
    requires javafx.fxml;
    requires json.simple;
    requires junit;
    requires org.fxmisc.richtext;
    requires org.fxmisc.flowless;
    requires reactfx;
    
    opens com.controllers to javafx.fxml;
    exports com.controllers;
    opens com.javajambcoding to javafx.fxml;
    exports com.javajambcoding;
    opens com.model to javafx.fxml;
    exports com.model;
}
