
package fr.esiee.eisc.metacommand;

import fr.esiee.eisc.data.Value;
import java.util.Map;

public class Vars implements Metacommand {

    private final Map<String, Value> map_value;

    public Vars(Map<String, Value> values) {

        if (values == null) {
            throw new IllegalArgumentException("Variable map cannot be null");
        }

        map_value = values;
    }

    @Override
    public void execute(String arg) {

        if (arg != null && !arg.isBlank()) {
            System.out.println("Error: /vars takes no arguments");
            return;
        }

        if (map_value.isEmpty()) {
            System.out.println("No variables defined.");
        } else {
            for (String e : map_value.keySet()) {
                System.out.println(e + " = " + map_value.get(e));
            }
        }
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println(
                "    Usage: /vars\n" +
                        "    Displays all local variables and their values.\n"
        );
    }

    @Override
    public void getShortHelp() {
        System.out.println("/vars : displays all local variables");
    }
}
