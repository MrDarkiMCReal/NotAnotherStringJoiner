package org.mrdarkimc.notanotherstringjoiner.loaders.PlaceholdersLoader;

import org.mrdarkimc.notanotherstringjoiner.NASJLog;
import org.mrdarkimc.notanotherstringjoiner.NotAnotherStringJoiner;
import org.mrdarkimc.notanotherstringjoiner.loaders.AbstractExtensionLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
//todo refactor this trash to PlaceholderAction
public class PlaceholderExtensionLoader extends AbstractExtensionLoader {
    private List<Placeholder> placeholders = new ArrayList<>();
    private final String extensionFormat = ".ph";

    @Override
    public void loadAll() throws IOException {
        List<String> lines = loadAll(".ph");
        this.placeholders = convertLines(lines);

    }

    private List<Placeholder> convertLines(List<String> lines) {
        List<Placeholder> local = new ArrayList<>();
        for (String line : lines) {
            if (line.startsWith("[") && line.endsWith("]")) {
                line = line.substring(1, line.length() - 1);
                String[] parts = line.split(",replacement=");
                if (parts.length != 2) continue;

                String regexPart = parts[0].trim();
                String replacement = parts[1].trim();

                if (regexPart.startsWith("regex=")) {
                    String regex = regexPart.substring("regex=".length());
                    Pattern pattern = Pattern.compile(regex);
                    local.add(new Placeholder(pattern, replacement));
                }
            }
        }
        return local;
    }

    @Override
    public List<String> load(String filenameWithExtension) throws IOException {
        List<String> load = super.load(filenameWithExtension);
        placeholders = convertLines(load);
        return load;
    }

    @Override
    public void applyFormat(List<String> textValues) {
        textValues.replaceAll(this::applyOne);
    }

    @Override
    public List<String> getFileNames() {
        try (Stream<Path> paths = Files.list(Paths.get(baseDirectory))) {
            return paths
                    .filter(s -> s.toString().toLowerCase().endsWith(extensionFormat.toLowerCase()))
                    .map(Path::getFileName)
                    .map(Path::toString)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Error reading directory: " + baseDirectory, e);
        }
    }

    private String applyOne(String value) {
        for (Placeholder placeholder : placeholders) {
            Matcher matcher = placeholder.pattern.matcher(value);
            NASJLog.log("Handling placeholder: " + placeholder.pattern);
            NASJLog.log("Replacement: " + placeholder.replacement);
            if (matcher.matches()) {
                NASJLog.log("Matches");
                List<String> groups = new ArrayList<>();
                for (int i = 1; i <= matcher.groupCount(); i++) {
                    groups.add(matcher.group(i));
                }
                String ret = String.format(placeholder.replacement, groups.toArray());
                NASJLog.log("Returning: " + ret);
                return ret;
            }
        }
        NASJLog.log("Returning: " + value);
        return value;
    }

}
