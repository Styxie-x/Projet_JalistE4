package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Rotate implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.size() != 2) {
            throw new IllegalArgumentException("Usage: rotate <list or string> <positions>");
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        int positions = Sequence.integer(args.get(1));
        if (!result.isEmpty()) {
            Collections.rotate(result, -Math.floorMod(positions, result.size()));
        }
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: rotate <list or string> <positions>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("rotate shifts elements to the left");
    }
}
