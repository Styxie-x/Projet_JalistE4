package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Shuffle implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 1) {
            throw new IllegalArgumentException("Usage: shuffle <list or string>");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        Collections.shuffle(result);
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: shuffle <list or string>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("shuffle puts the elements in random order");
    }
}
