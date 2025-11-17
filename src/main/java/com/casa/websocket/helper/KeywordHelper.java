package com.casa.websocket.helper;

import java.util.Arrays;
import java.util.List;

public class KeywordHelper {
    public static List<String> censoredKeyword = Arrays.asList("anjing", "babi", "kontol");

    public static String keywordToRegex(String keyword) {
        StringBuilder sb = new StringBuilder();
        for(char c : keyword.toCharArray()) {
            sb.append(c).append("+");
        }
        return sb.toString();
    }

    public static String censorText(String input) {
        String result = input;

        for(String bad : censoredKeyword) {
            String regex = keywordToRegex(bad);
            String replacement = "*".repeat(bad.length());

            result = result.replaceAll("(?i)" + regex, replacement);
        }

        return result;
    }
}
