package org.mrdarkimc.notanotherstringjoiner.utils;

import org.mrdarkimc.notanotherstringjoiner.texts.TextBlock;

import java.util.ArrayList;
import java.util.List;

public class TextJoiner {
    public static List<String> join(TextBlock tb1, TextBlock tb2){
        List<String> text1 = tb1.getText();
        List<String> text2 = tb2.getText();
        int size = Math.max(text1.size(),text2.size());

        List<String> result = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            String value1 = text1.get(i);
            String value2 = text2.get(i);
            String join = String.join(value1, value2);
            result.add(join);
        }
        return result;
    }
}
