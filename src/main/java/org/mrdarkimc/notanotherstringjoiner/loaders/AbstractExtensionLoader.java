package org.mrdarkimc.notanotherstringjoiner.loaders;

import java.io.*;
import java.util.*;

public abstract class AbstractExtensionLoader implements ExtensionLoader {
    protected static String baseDirectory = "D:/NotAnotherStringJoinerFiles";

    public List<String> loadAll(String extension) throws IOException {
        List<String> lines = new ArrayList<>();

        File dir = new File(baseDirectory);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new IOException("Base directory does not exist: " + baseDirectory);
        }

        File[] files = dir.listFiles((d, name) -> name.toLowerCase().endsWith(extension));
        if (files == null) return lines;

        for (File file : files) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty() && !line.startsWith("#")) {
                        lines.add(line);
                    }
                }
            }
        }

        return lines;
    }

    @Override
    public List<String> load(String filenameWithExtension) throws IOException {
        List<String> lines = new ArrayList<>();

        File dir = new File(baseDirectory);
        if (!dir.exists() || !dir.isDirectory()) {
            throw new IOException("Base directory does not exist: " + baseDirectory);
        }

        File[] files = dir.listFiles((d, name) -> name.equalsIgnoreCase(filenameWithExtension));
        if (files == null) return lines;
        lines = processLoad(files);

        return lines;
    }

    private List<String> processLoad(File[] files) throws IOException {
        List<String> lines = new ArrayList<>();
        for (File file : files) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (!line.isEmpty() && !line.startsWith("#")) {
                        lines.add(line);
                    }
                }
            }
        }
        return lines;
    }

    public abstract void loadAll() throws IOException;
}
