package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class Uniq implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 1) {
            throw new IllegalArgumentException("Usage: uniq <list or string>");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        result = new ArrayList<>(new LinkedHashSet<>(result));
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: uniq <list or string>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("uniq removes duplicates and keeps the first occurrence");
    }
}
