package fr.esiee.eisc.command;

import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Append implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.isEmpty()) {
            throw new IllegalArgumentException("append needs a list or a string as first argument");
        }
        Value first = args.get(0);
        if (first instanceof StringValue str) {
            StringBuilder result = new StringBuilder(str.getVal());
            for (int i = 1; i < args.size(); i++) {
                result.append(stringArgument(args.get(i), i + 1));
            }
            return new StringValue(result.toString());
        }
        if (first instanceof ListValue list) {
            List<String> result = new ArrayList<>(list.getVal());
            for (int i = 1; i < args.size(); i++) {
                result.add(stringArgument(args.get(i), i + 1));
            }
            return new ListValue(result);
        }
        throw new IllegalArgumentException("append expects a list or string as its first argument");
    }

    private String stringArgument(Value val, int position) {
        if (val instanceof StringValue str) {
            return str.getVal();
        }
        throw new IllegalArgumentException("append: argument " + position + " must be a string");
    }

    @Override
    public void getDetailedHelp() {
        this.getShortHelp();
        System.out.println(
                "    Usage:\n" +
                "        append [\"a\"] \"b\" \"c\": returns [\"a\", \"b\", \"c\"]\n" +
                "        append \"a\" \"bc\": returns \"abc\"\n" +
                "        $a = append $a \"x\": new list = $a followed by \"x\"\n");
    }

    @Override
    public void getShortHelp() {
        System.out.println("append adds strings to a list or string");
    }
}
