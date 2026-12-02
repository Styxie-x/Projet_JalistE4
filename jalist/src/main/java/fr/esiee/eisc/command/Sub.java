package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.List;
import java.util.Map;

public class Sub implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 3) {
            throw new IllegalArgumentException("Usage: sub <list or string> <start> <end>");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        int start = Sequence.integer(args.get(1));
        int end = Sequence.integer(args.get(2));
        if (start < 0 || end < start || end > result.size()) {
            throw new IllegalArgumentException("sub indices are out of range");
        }
        return Sequence.result(first, result.subList(start, end));
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: sub <list or string> <start> <end>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("sub extracts elements from start up to end (excluded)");
    }
}
