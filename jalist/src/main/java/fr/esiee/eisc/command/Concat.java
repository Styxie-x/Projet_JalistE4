package fr.esiee.eisc.command;

import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.List;
import java.util.Map;

public class Concat implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.isEmpty()) {
            return new ListValue(List.of());
        }
        Value first = args.get(0);
        List<String> result = Sequence.elements(first);
        for (int i = 1; i < args.size(); i++) {
            result.addAll(Sequence.elements(args.get(i), first));
        }
        return Sequence.result(first, result);
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: concat [<list> ...] or concat <string> [<string> ...]");
    }

    @Override
    public void getShortHelp() {
        System.out.println("concat joins lists or strings in order");
    }
}
