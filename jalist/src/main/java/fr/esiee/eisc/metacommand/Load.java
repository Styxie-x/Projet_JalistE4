package fr.esiee.eisc.metacommand;

import fr.esiee.eisc.data.Value;

import java.io.IOException;
import java.util.Map;

public class Load implements Metacommand {

    private final Map<String, Value> map_value;

    public Load(Map<String, Value> values) {
        map_value = values;
    }

    @Override
    public void execute(String arg) {
        try {
            Map<String, Value> loaded = VariableFile.load(VariableFile.path(arg));
            map_value.clear();
            map_value.putAll(loaded);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: /load: " + e.getMessage());
        }
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: /load <filename>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("/load : replaces the current variables with the saved variables");
    }
}
