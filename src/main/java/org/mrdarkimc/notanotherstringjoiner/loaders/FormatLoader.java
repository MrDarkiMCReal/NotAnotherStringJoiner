package org.mrdarkimc.notanotherstringjoiner.loaders;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FormatLoader {
    private final List<FormatRule> rules = new ArrayList<>();
    private final String fileName;

    public FormatLoader(String fileName) {
        this.fileName = fileName;
    }

    public void load() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                if (line.startsWith("[") && line.endsWith("]")) {
                    line = line.substring(1, line.length() - 1); // убираем [ ]
                    String[] parts = line.split(",replacement=");
                    if (parts.length != 2) continue;

                    String regexPart = parts[0].trim();
                    String replacement = parts[1].trim();

                    if (regexPart.startsWith("regex=")) {
                        String regex = regexPart.substring("regex=".length());
                        Pattern pattern = Pattern.compile(regex);
                        rules.add(new FormatRule(pattern, replacement));
                    }
                }
            }
        }
    }

    public List<String> applyFormat(List<String> values) {
        List<String> result = new ArrayList<>();
        for (String value : values) {
            result.add(applyOne(value));
        }
        return result;
    }

    private String applyOne(String value) {
        for (FormatRule rule : rules) {
            Matcher matcher = rule.pattern.matcher(value);
            if (matcher.matches()) {
                List<String> groups = new ArrayList<>();
                for (int i = 1; i <= matcher.groupCount(); i++) {
                    groups.add(matcher.group(i));
                }
                return String.format(rule.replacement.replace("%s", "%s"), groups.toArray());
            }
        }
        return value;
    }

    private static class FormatRule {
        Pattern pattern;
        String replacement;

        public FormatRule(Pattern pattern, String replacement) {
            this.pattern = pattern;
            this.replacement = replacement;
        }
    }
}