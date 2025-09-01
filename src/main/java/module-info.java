module org.mrdarkimc.notanotherstringjoiner {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.mrdarkimc.notanotherstringjoiner to javafx.fxml;
    exports org.mrdarkimc.notanotherstringjoiner;
    exports org.mrdarkimc.notanotherstringjoiner.fxcontrollers;
    opens org.mrdarkimc.notanotherstringjoiner.fxcontrollers to javafx.fxml;
    exports org.mrdarkimc.notanotherstringjoiner.texts;
    opens org.mrdarkimc.notanotherstringjoiner.texts to javafx.fxml;
    exports org.mrdarkimc.notanotherstringjoiner.service;
    opens org.mrdarkimc.notanotherstringjoiner.service to javafx.fxml;
    exports org.mrdarkimc.notanotherstringjoiner.utils;
    opens org.mrdarkimc.notanotherstringjoiner.utils to javafx.fxml;
    exports org.mrdarkimc.notanotherstringjoiner.texts.actions;
    opens org.mrdarkimc.notanotherstringjoiner.texts.actions to javafx.fxml;
}