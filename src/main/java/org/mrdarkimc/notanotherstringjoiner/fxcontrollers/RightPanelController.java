package org.mrdarkimc.notanotherstringjoiner.fxcontrollers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import org.mrdarkimc.notanotherstringjoiner.NASJLog;
import org.mrdarkimc.notanotherstringjoiner.texts.TextBlock;
import org.mrdarkimc.notanotherstringjoiner.loaders.PlaceholdersLoader.PlaceholderExtensionLoader;

public class RightPanelController {

    @FXML
    private TextArea right_input_text;

    @FXML
    private CheckBox right_lowercase_checkbox;

    @FXML
    private CheckBox right_removespace_checkbox;

    @FXML
    private CheckBox right_removeempty_checkbox;

    @FXML
    private CheckBox right_template_checkbox;

    @FXML
    private TextField right_template_field;

    @FXML
    private Button right_transform_button;

    @FXML
    private Button right_undo_button;

    @FXML
    private CheckBox right_trim_checkbox;

    @FXML
    private CheckBox right_uppercase_checkbox;
    @FXML
    private CheckBox right_use_loaders_checkbox;

    @FXML
    private ChoiceBox<String> right_placeholder_choicebox;

    private TextBlock textBlock;
    private PlaceholderExtensionLoader placeholderLoader;

    @FXML
    void initialize() {
        textBlock = new TextBlock(right_input_text);
        this.placeholderLoader = new PlaceholderExtensionLoader();
        

        try {
            right_placeholder_choicebox.getItems().addAll(placeholderLoader.getFileNames());
            if (!right_placeholder_choicebox.getItems().isEmpty()) {
                right_placeholder_choicebox.setValue(right_placeholder_choicebox.getItems().getFirst());
            }
        } catch (Exception e) {
            NASJLog.log("Error loading placeholder files: " + e.getMessage());
        }
    }

    @FXML
    void rightTextInputOnInputChange(KeyEvent event) {
        textBlock.fetchTextFromInput();
        NASJLog.log("Fetched right text");
    }

    @FXML
    void rightTemplateOnInputChange(KeyEvent event) {

    }

    @FXML
    void rightPlaceholderOnSelectionChange(ActionEvent event) {
        String selectedFile = right_placeholder_choicebox.getValue();
        if (selectedFile != null && !selectedFile.isEmpty()) {
            textBlock.setAndLoadExtension(placeholderLoader, selectedFile);
            NASJLog.log("Loaded placeholder file: " + selectedFile);
        }
    }

    @FXML
    void rightTransform(ActionEvent event) {

        if (right_use_loaders_checkbox.isSelected()) {

            String selectedFile = right_placeholder_choicebox.getValue();
            if (selectedFile != null && !selectedFile.isEmpty()) {
                textBlock.setAndLoadExtension(placeholderLoader, selectedFile);
                NASJLog.log("Loaded placeholder file: " + selectedFile);
            }
        }
        
        if (right_lowercase_checkbox.isSelected()) {
            textBlock.getActions().prepareLowerCase();
        }
        if (right_uppercase_checkbox.isSelected()) {
            textBlock.getActions().prepareUpperCase();
        }
        if (right_trim_checkbox.isSelected()) {
            textBlock.getActions().prepareTrim();
        }
        if (right_removespace_checkbox.isSelected()) {
            textBlock.getActions().prepareRemoveSpaces();
        }
        if (right_removeempty_checkbox.isSelected()) {
            textBlock.getActions().prepareRemoveEmpty();
        }
        if (right_template_checkbox.isSelected() && !right_template_field.getText().isEmpty()) {
            textBlock.getActions().prepareFormat(right_template_field.getText());
        }
        textBlock.transform();
        NASJLog.log("Transformed right text with selected actions");
    }

    @FXML
    void rightUndo(ActionEvent event) {
        textBlock.undoTransform();
        NASJLog.log("Undo transform for right text");
    }

    public TextBlock getTextBlock() {
        return textBlock;
    }

}
