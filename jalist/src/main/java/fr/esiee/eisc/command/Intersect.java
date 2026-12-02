package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class Intersect implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.isEmpty()) {
            throw new IllegalArgumentException("intersect expects at least one list or string");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        for (int i = 1; i < args.size(); i++) {
            result.retainAll(new HashSet<>(Sequence.elements(args.get(i), first)));
        }
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: intersect <list or string> [<same type> ...]");
    }

    @Override
    public void getShortHelp() {
        System.out.println("intersect keeps shared elements in the first argument's order");
    }
}
