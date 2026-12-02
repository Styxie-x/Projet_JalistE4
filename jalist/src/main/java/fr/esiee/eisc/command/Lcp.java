package fr.esiee.eisc.command;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.List;
import java.util.Map;

public class Lcp implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.isEmpty()) {
            throw new IllegalArgumentException("lcp expects at least one list or string");
        }
        Value first = args.get(0);
        List<String> elements = Sequence.elements(first);
        int length = elements.size();
        for (int i = 1; i < args.size(); i++) {
            List<String> next = Sequence.elements(args.get(i), first);
            int j = 0;
            while (j < length && j < next.size() && elements.get(j).equals(next.get(j))) {
                j++;
            }
            length = j;
        }
        return new IntValue(length);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: lcp <list or string> [<same type> ...]");
    }

    @Override
    public void getShortHelp() {
        System.out.println("lcp returns the length of the longest common prefix");
    }
}
