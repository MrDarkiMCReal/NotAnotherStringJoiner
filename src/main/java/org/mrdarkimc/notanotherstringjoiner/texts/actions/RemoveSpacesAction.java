package org.mrdarkimc.notanotherstringjoiner.texts.actions;

import java.util.List;

public class RemoveSpacesAction implements Action {
    @Override
    public void apply(List<String> list) {
        list.replaceAll(elem -> elem.replaceAll("\\s+", ""));
    }
}
