package fr.esiee.eisc.command;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.List;
import java.util.Map;

public class Find implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 2 || !(args.get(1) instanceof StringValue search)) {
            throw new IllegalArgumentException("find expects a list or string, then a string to find");
        }
        Value first = args.get(0);
        if (first instanceof StringValue str) {
            String text = str.getVal();
            int index = text.indexOf(search.getVal());
            if (index < 0) {
                return new IntValue(-1);
            }
            return new IntValue(text.codePointCount(0, index));
        }
        if (first instanceof ListValue list) {
            return new IntValue(list.getVal().indexOf(search.getVal()));
        }
        throw new IllegalArgumentException("find expects a list or string as its first argument");
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: find <list or string> <string>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("find returns the first matching index, or -1");
    }
}
