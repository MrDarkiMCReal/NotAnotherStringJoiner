package org.mrdarkimc.notanotherstringjoiner.loaders;

import java.io.IOException;
import java.util.List;

public interface ExtensionLoader {
    void loadAll() throws IOException;
    List<String> load(String filenameWithExtension) throws IOException;

    void applyFormat(List<String> textValues);
    public List<String> getFileNames();
}
