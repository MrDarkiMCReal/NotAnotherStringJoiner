package org.mrdarkimc.notanotherstringjoiner.fxcontrollers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import org.mrdarkimc.notanotherstringjoiner.NASJLog;
import org.mrdarkimc.notanotherstringjoiner.service.TextService;
import org.mrdarkimc.notanotherstringjoiner.texts.TextBlock;

import java.io.IOException;
import java.util.List;

public class MainSceneController {

    @FXML
    private AnchorPane leftPanelContainer;

    @FXML
    private AnchorPane rightPanelContainer;

    @FXML
    private Button transform_and_join;

    private LeftPanelController leftPanelController;
    private RightPanelController rightPanelController;
    private final TextService service;

    public MainSceneController() {
        this.service = new TextService();
    }

    @FXML
    void initialize() {
        try {
            FXMLLoader leftLoader = new FXMLLoader(getClass().getResource("/org/mrdarkimc/notanotherstringjoiner/LeftPanel.fxml"));
            AnchorPane leftPanel = leftLoader.load();
            leftPanelController = leftLoader.getController();
            leftPanelContainer.getChildren().add(leftPanel);

            FXMLLoader rightLoader = new FXMLLoader(getClass().getResource("/org/mrdarkimc/notanotherstringjoiner/RightPanel.fxml"));
            AnchorPane rightPanel = rightLoader.load();
            rightPanelController = rightLoader.getController();
            rightPanelContainer.getChildren().add(rightPanel);

            service.setLeft(leftPanelController.getTextBlock());
            service.setRight(rightPanelController.getTextBlock());
            
        } catch (IOException e) {
            NASJLog.log("Error loading panels: " + e.getMessage());
        }
    }

    @FXML
    void transformAndJoin(ActionEvent event) {
        TextBlock left = leftPanelController.getTextBlock();
        TextBlock right = rightPanelController.getTextBlock();

        service.setLeft(left);
        service.setRight(right);

        List<String> join = service.join();
        String text = String.join("\n", join);
        System.out.println(text);
        NASJLog.log("Joined text: " + text);
        //todo show text to user
    }
}