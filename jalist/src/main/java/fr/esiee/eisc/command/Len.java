package fr.esiee.eisc.command;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.List;
import java.util.Map;

public class Len implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 1) {
            throw new IllegalArgumentException("len takes exactly one argument");
        }
        Value v = args.get(0);
        if (v instanceof ListValue list) {
            return new IntValue(list.getVal().size());
        }
        if (v instanceof StringValue str) {
            return new IntValue(str.getVal().codePointCount(0, str.getVal().length()));
        }
        throw new IllegalArgumentException("len expects a list or a string");
    }

    @Override
    public void getDetailedHelp() {
        this.getShortHelp();
        System.out.println(
                "    Usage:\n" +
                "        len [\"a\", \"b\"]: returns 2\n" +
                "        len \"abc\": returns 3\n" +
                "        $n = len $a: stores the length of $a in $n\n");
    }

    @Override
    public void getShortHelp() {
        System.out.println("len returns the number of elements of a list (or characters of a string)");
    }
}
