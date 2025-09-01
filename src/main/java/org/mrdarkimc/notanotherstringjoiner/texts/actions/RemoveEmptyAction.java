package org.mrdarkimc.notanotherstringjoiner.texts.actions;

import java.util.Collections;
import java.util.List;

public class RemoveEmptyAction implements Action{
    @Override
    public void apply(List<String> list) {
        list.removeAll(Collections.singleton(""));
    }
}
