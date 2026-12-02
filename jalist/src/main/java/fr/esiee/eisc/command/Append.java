package fr.esiee.eisc.command;

import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.util.ArgumentParser;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Append implements Command {

    @Override
    public Value execute(String arg, Map<String, Value> variables) {
        List<Value> args = ArgumentParser.parse(arg, variables);
        if (args.isEmpty()) {
            throw new IllegalArgumentException("append needs a list as first argument");
        }
        if (!(args.get(0) instanceof ListValue first)) {
            throw new IllegalArgumentException("append: first argument must be a list");
        }
        // nouvelle liste : on ne modifie jamais l'ancienne (immutabilité)
        List<String> result = new ArrayList<>(first.getVal());
        for (int i = 1; i < args.size(); i++) {
            if (!(args.get(i) instanceof StringValue str)) {
                throw new IllegalArgumentException("append: argument " + (i + 1) + " must be a string");
            }
            result.add(str.getVal());
        }
        return new ListValue(result);
    }

    @Override
    public void getDetailedHelp() {
        this.getShortHelp();
        System.out.println(
                "    Usage:\n" +
                "        append [\"a\"] \"b\" \"c\": returns [\"a\", \"b\", \"c\"]\n" +
                "        $a = append $a \"x\": new list = $a followed by \"x\"\n");
    }

    @Override
    public void getShortHelp() {
        System.out.println("append returns a new list: the given list followed by extra strings");
    }
}
