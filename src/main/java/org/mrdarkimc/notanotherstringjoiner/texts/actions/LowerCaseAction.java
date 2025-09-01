package org.mrdarkimc.notanotherstringjoiner.texts.actions;

import java.util.List;

public class LowerCaseAction implements Action{
    @Override
    public void apply(List<String> list) {
        list.replaceAll(String::toLowerCase);
    }
}
