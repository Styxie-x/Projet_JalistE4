package fr.esiee.eisc.command;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;

import java.util.ArrayList;
import java.util.List;

final class Sequence {

    private Sequence() {
    }

    // Work on a copy so a command cannot modify the original value.
    static List<String> elements(Value val) {
        if (val instanceof ListValue list) {
            return new ArrayList<>(list.getVal());
        }
        if (val instanceof StringValue str) {
            List<String> result = new ArrayList<>();
            String text = str.getVal();
            for (int i = 0; i < text.length();) {
                int end = text.offsetByCodePoints(i, 1);
                result.add(text.substring(i, end));
                i = end;
            }
            return result;
        }
        throw new IllegalArgumentException("Expected a list or a string");
    }

    static List<String> elements(Value val, Value first) {
        if (val.getClass() != first.getClass()) {
            throw new IllegalArgumentException("Expected arguments of the same type");
        }
        return elements(val);
    }

    static Value result(Value first, List<String> elements) {
        if (first instanceof StringValue) {
            return new StringValue(String.join("", elements));
        }
        return new ListValue(elements);
    }

    static int integer(Value val) {
        if (val instanceof IntValue number) {
            return number.getVal();
        }
        throw new IllegalArgumentException("Expected an integer");
    }

    static int compare(String a, String b) {
        int i = 0;
        int j = 0;
        while (i < a.length() && j < b.length()) {
            int left = a.codePointAt(i);
            int right = b.codePointAt(j);
            if (left != right) {
                return Integer.compare(left, right);
            }
            i += Character.charCount(left);
            j += Character.charCount(right);
        }
        return Integer.compare(a.length() - i, b.length() - j);
    }
}
