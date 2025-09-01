package org.mrdarkimc.notanotherstringjoiner.loaders.PlaceholdersLoader;

import java.util.regex.Pattern;

public class Placeholder {
    public Pattern pattern;
    public String replacement;

    public Placeholder(Pattern pattern, String replacement) {
        this.pattern = pattern;
        this.replacement = replacement;
    }

}
