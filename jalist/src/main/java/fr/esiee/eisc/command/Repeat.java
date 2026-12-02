package fr.esiee.eisc.command;

import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Repeat implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 2) {
            throw new IllegalArgumentException("repeat expects a list or string, then a count");
        }
        Value first = args.get(0);
        List<String> elements = Sequence.elements(first);
        int count = Sequence.integer(args.get(1));
        if (count < 0) {
            throw new IllegalArgumentException("repeat count must be non-negative");
        }
        if (elements.isEmpty() || count == 0) {
            return Sequence.result(first, List.of());
        }
        long size = (long) elements.size() * count;
        long outputSize = size;
        if (first instanceof StringValue str) {
            outputSize = (long) str.getVal().length() * count;
        }
        if (size > Integer.MAX_VALUE - 8 || outputSize > Integer.MAX_VALUE - 8) {
            throw new IllegalArgumentException("repeat result is too large");
        }
        if (first instanceof StringValue str) {
            return new StringValue(str.getVal().repeat(count));
        }
        List<String> result = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            result.addAll(elements);
        }
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: repeat <list or string> <count>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("repeat repeats a list or string");
    }
}
