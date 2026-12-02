package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Swap implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 3) {
            throw new IllegalArgumentException("Usage: swap <list or string> <index> <index>");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        int i = Sequence.integer(args.get(1));
        int j = Sequence.integer(args.get(2));
        if (i < 0 || j < 0 || i >= result.size() || j >= result.size()) {
            throw new IllegalArgumentException("swap indices are out of range");
        }
        Collections.swap(result, i, j);
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: swap <list or string> <index> <index>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("swap exchanges two elements");
    }
}
