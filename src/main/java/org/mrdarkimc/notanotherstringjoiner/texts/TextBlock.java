package org.mrdarkimc.notanotherstringjoiner.texts;

import javafx.scene.control.TextArea;
import org.mrdarkimc.notanotherstringjoiner.NASJLog;
import org.mrdarkimc.notanotherstringjoiner.loaders.ExtensionLoader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;

public class TextBlock {
    private TextArea textArea;
    private PreparedActions actions = new PreparedActions();
    private List<String> text = new ArrayList<>();
    private Stack<List<String>> cache = new Stack<>();
    private long previousUndoBeenPressed = 0;
    private int cooldownInMilis = 500;
    //todo refactor this trash. Лоадер не должен быть частью обьекта
    //todo должно быть несколько лоадеров для экземпляра.
    //как минимум создать класс extensions, который будет хранить все это дело
    private ExtensionLoader extensionLoader;

    public PreparedActions getActions() {
        return actions;
    }

    public void fetchTextFromInput() {
        fill(textArea.getText());
    }

    public TextBlock(TextArea textArea) {
        this.textArea = textArea;
    }

    public List<String> getText() {
        return text;
    }

    public void fill(String bigtext) {
        String[] split = bigtext.split("\n");
        this.text = Arrays.stream(split).collect(Collectors.toCollection(ArrayList::new));
    }

    public void setAndLoadExtension(ExtensionLoader extensionLoader, String filename) {
        this.extensionLoader = extensionLoader;
        try {
            extensionLoader.load(filename);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void applyLoadedExtension() {
        extensionLoader.applyFormat(text);
    }

    public void transform() {
        cache();
        actions.transform(text);
        updateText();
    }

    private void cache() {
        cache.push(new ArrayList<>(text));
        previousUndoBeenPressed = System.currentTimeMillis();
    }

    public void undoTransform() {
        if (previousUndoBeenPressed != 0) {
            if (cache.isEmpty()) {
                NASJLog.log("Cache is empty");
                return;
            }
            long now = System.currentTimeMillis();
            int timeEstimated = (int) (now - previousUndoBeenPressed);
            if (timeEstimated >= cooldownInMilis) {
                this.text = cache.pop();
                updateText();
                previousUndoBeenPressed = System.currentTimeMillis();
                NASJLog.log("Undo successfully");
            }

        }
    }


    public void updateText() {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < text.size(); i++) {
            String s = text.get(i);
            if (!s.trim().isEmpty()) {
                result.add(s);
            }
        }
        textArea.setText(String.join("\n", result));
    }
}
