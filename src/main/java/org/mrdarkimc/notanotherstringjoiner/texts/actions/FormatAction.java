package org.mrdarkimc.notanotherstringjoiner.texts.actions;

import java.util.List;

public class FormatAction implements Action{
    private String format = "%s";

    public FormatAction(String format) {
        this.format = format;
    }

    @Override
    public void apply(List<String> list) {
        list.replaceAll(e -> String.format(format,e));
    }
}
