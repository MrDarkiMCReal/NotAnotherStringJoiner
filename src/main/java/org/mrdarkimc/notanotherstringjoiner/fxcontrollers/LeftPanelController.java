package org.mrdarkimc.notanotherstringjoiner.fxcontrollers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.event.ActionEvent;
import org.mrdarkimc.notanotherstringjoiner.NASJLog;
import org.mrdarkimc.notanotherstringjoiner.texts.TextBlock;
import org.mrdarkimc.notanotherstringjoiner.loaders.PlaceholdersLoader.PlaceholderExtensionLoader;

import java.util.List;

public class LeftPanelController {

    @FXML
    private TextArea left_input_text;

    @FXML
    private CheckBox left_lowercase_checkbox;

    @FXML
    private CheckBox left_removespace_checkbox;

    @FXML
    private CheckBox left_removeempty_checkbox;

    @FXML
    private CheckBox left_template_checkbox;

    @FXML
    private TextField left_template_field;

    @FXML
    private Button left_transform_button;

    @FXML
    private Button left_undo_button;

    @FXML
    private CheckBox left_trim_checkbox;

    @FXML
    private CheckBox left_uppercase_checkbox;
    @FXML
    private CheckBox left_use_loaders_checkbox;

    @FXML
    private ChoiceBox<String> left_placeholder_choicebox;

    private TextBlock textBlock;
    private PlaceholderExtensionLoader placeholderLoader;

    @FXML
    void initialize() {
        this.textBlock = new TextBlock(left_input_text);
        this.placeholderLoader = new PlaceholderExtensionLoader();
        

        try {
            List<String> fileNames = placeholderLoader.getFileNames();
            System.out.println("List of files to add: " + fileNames);
            left_placeholder_choicebox.getItems().addAll(fileNames);
            if (!left_placeholder_choicebox.getItems().isEmpty()) {
                left_placeholder_choicebox.setValue(left_placeholder_choicebox.getItems().getFirst());
            }
        } catch (Exception e) {
            NASJLog.log("Error loading placeholder files: " + e.getMessage());
        }
    }

    @FXML
    void leftTextInputOnInputChange(KeyEvent event) {
        textBlock.fetchTextFromInput();
        NASJLog.log("Fetched left text");
    }

    @FXML
    void leftTemplateOnInputChange(KeyEvent event) {

    }

    @FXML
    void leftPlaceholderOnSelectionChange(ActionEvent event) {
        String selectedFile = left_placeholder_choicebox.getValue();
        if (selectedFile != null && !selectedFile.isEmpty()) {
            textBlock.setAndLoadExtension(placeholderLoader, selectedFile);
            NASJLog.log("Loaded placeholder file: " + selectedFile);
        }
    }

    @FXML
    void leftTransform(ActionEvent event) {
        if (left_use_loaders_checkbox.isSelected()) {

            String selectedFile = left_placeholder_choicebox.getValue();
            if (selectedFile != null && !selectedFile.isEmpty()) {
                textBlock.setAndLoadExtension(placeholderLoader, selectedFile);
                NASJLog.log("Loaded placeholder file: " + selectedFile);
            }
        }
        if (left_lowercase_checkbox.isSelected()) {
            textBlock.getActions().prepareLowerCase();
        }
        if (left_uppercase_checkbox.isSelected()) {
            textBlock.getActions().prepareUpperCase();
        }
        if (left_trim_checkbox.isSelected()) {
            textBlock.getActions().prepareTrim();
        }
        if (left_removespace_checkbox.isSelected()) {
            textBlock.getActions().prepareRemoveSpaces();
        }
        if (left_removeempty_checkbox.isSelected()) {
            textBlock.getActions().prepareRemoveEmpty();
        }
        if (left_template_checkbox.isSelected() && !left_template_field.getText().isEmpty()) {
            textBlock.getActions().prepareFormat(left_template_field.getText());
        }

        textBlock.transform();
        NASJLog.log("Transformed left text with selected actions");
    }

    @FXML
    void leftUndo(ActionEvent event) {
        textBlock.undoTransform();
        NASJLog.log("Undo transform for left text");
    }

    public TextBlock getTextBlock() {
        return textBlock;
    }

}
