package fr.esiee.eisc.util;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Transforme la chaîne d'arguments brute d'une commande en liste de Value.
 * Partagé par toutes les commandes (len, append, concat, sort...).
 */
public final class ArgumentParser {

    private ArgumentParser() {}

    /** Découpe "$a "x y" [\"a\", \"b\"] 3" en Values : variable, chaîne, liste, entier. */
    public static List<Value> parse(String arg, Map<String, Value> variables) {
        List<Value> values = new ArrayList<>();
        for (String token : tokenize(arg)) {
            values.add(resolve(token, variables));
        }
        return values;
    }

    /** Découpe selon les espaces, en gardant ensemble "..." et [...]. */
    static List<String> tokenize(String arg) {
        List<String> tokens = new ArrayList<>();
        if (arg == null) {
            return tokens;
        }
        int i = 0;
        while (i < arg.length()) {
            char c = arg.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }
            int start = i;
            if (c == '"') {
                i = endOfString(arg, i);
            } else if (c == '[') {
                i = endOfList(arg, i);
            } else {
                while (i < arg.length() && !Character.isWhitespace(arg.charAt(i))) {
                    i++;
                }
            }
            if (i < arg.length() && !Character.isWhitespace(arg.charAt(i))) {
                throw new IllegalArgumentException("Arguments must be separated by spaces");
            }
            tokens.add(arg.substring(start, i));
        }
        return tokens;
    }

    // renvoie l'indice juste après le guillemet fermant
    private static int endOfString(String s, int start) {
        int end = s.indexOf('"', start + 1);
        if (end == -1) {
            throw new IllegalArgumentException("Unterminated string literal");
        }
        return end + 1;
    }

    // renvoie l'indice juste après le crochet fermant (en ignorant les ] dans les chaînes)
    private static int endOfList(String s, int start) {
        int i = start + 1;
        while (i < s.length()) {
            char c = s.charAt(i);
            if (c == '"') {
                i = endOfString(s, i);
            } else if (c == ']') {
                return i + 1;
            } else {
                i++;
            }
        }
        throw new IllegalArgumentException("Unterminated list literal");
    }

    /** Un token -> une Value. */
    static Value resolve(String token, Map<String, Value> variables) {
        if (token.startsWith("$")) {
            Value v = variables.get(token);
            if (v == null) {
                throw new IllegalArgumentException("Unknown variable " + token);
            }
            return v;
        }
        if (token.startsWith("\"")) {
            return new StringValue(token.substring(1, token.length() - 1));
        }
        if (token.startsWith("[")) {
            return parseList(token.substring(1, token.length() - 1));
        }
        try {
            return new IntValue(Integer.parseInt(token));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid argument: " + token);
        }
    }

    // contenu entre [ et ] : "a", "b", "c"
    private static ListValue parseList(String inner) {
        List<String> elements = new ArrayList<>();
        int i = 0;
        boolean expectElement = true;
        while (i < inner.length()) {
            char c = inner.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (c == ',' && !expectElement) {
                expectElement = true;
                i++;
            } else if (c == '"' && expectElement) {
                int end = endOfString(inner, i);
                elements.add(inner.substring(i + 1, end - 1));
                expectElement = false;
                i = end;
            } else {
                throw new IllegalArgumentException("Invalid list literal");
            }
        }
        if (expectElement && !elements.isEmpty()) {
            throw new IllegalArgumentException("Invalid list literal");
        }
        return new ListValue(elements);
    }
}
