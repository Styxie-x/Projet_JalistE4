package fr.esiee.eisc.command;
import fr.esiee.eisc.command.Command;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.Value;

import java.util.List;
import java.util.Map;

public class Empty_list implements Command {


    @Override
    public Value execute(String arg, Map<String, Value> value) {
        if (arg != null && !arg.isBlank()) {
            throw new IllegalArgumentException("empty_list takes no argument");
        }
        return new ListValue(List.of());
    }

    @Override
    public void getDetailedHelp() {
        this.getShortHelp();
        System.out.println(
                "    Usage:\n" +
                        "        empty_list: creates an empty list and assigns it to a newly generated variable (e.g. $tmp0).\n" +
                        "        $a = empty_list: creates an empty list and assigns it to variable $a.\n"
        );
    }


    @Override
    public void getShortHelp() {
        System.out.println("empty_list creates a new empty list");
    }


}
