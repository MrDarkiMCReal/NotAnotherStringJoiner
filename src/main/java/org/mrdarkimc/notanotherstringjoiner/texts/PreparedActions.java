package org.mrdarkimc.notanotherstringjoiner.texts;

import org.mrdarkimc.notanotherstringjoiner.texts.actions.*;

import java.util.ArrayList;
import java.util.List;

public class PreparedActions {
    private final List<Action> actions = new ArrayList<>();

    public void prepareLowerCase() {
        actions.add(new LowerCaseAction());
    }

    public void prepareUpperCase() {
        actions.add(new UpperCaseAction());
    }

    public void prepareTrim() {
        actions.add(new TrimAction());
    }

    public void prepareRemoveSpaces() {
        actions.add(new RemoveSpacesAction());
    }

    public void prepareRemoveEmpty() {
        actions.add(new RemoveEmptyAction());
    }
    public void prepareFormat(String format) {
        actions.add(new FormatAction(format));
    }

    public void transform(List<String> strings) {
        actions.forEach(a -> a.apply(strings));
        actions.clear();
    }
}
