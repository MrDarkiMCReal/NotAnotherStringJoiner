package org.mrdarkimc.notanotherstringjoiner.loaders.FormatsLoader;

import org.mrdarkimc.notanotherstringjoiner.loaders.AbstractExtensionLoader;

import org.mrdarkimc.notanotherstringjoiner.texts.actions.FormatAction;

import java.io.IOException;

import java.util.Collections;
import java.util.List;

import java.util.stream.Collectors;

public class FormatsExtensionLoader extends AbstractExtensionLoader {
    private List<FormatAction> formats;

    @Override
    public void loadAll() throws IOException {
        formats = loadAll(".frm").stream().map(FormatAction::new).collect(Collectors.toList());
    }

    @Override
    public void applyFormat(List<String> textValues) {
        formats.forEach(e -> e.apply(textValues));
    }

    @Override
    public List<String> getFileNames() {
        return Collections.singletonList(baseDirectory+"/ PUT UR FILES HERE");
    }

}
