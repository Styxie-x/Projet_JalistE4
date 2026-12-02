package fr.esiee.eisc.metacommand;

import fr.esiee.eisc.data.Value;

import java.io.IOException;
import java.util.Map;

public class Save implements Metacommand {

    private final Map<String, Value> map_value;

    public Save(Map<String, Value> values) {
        map_value = values;
    }

    @Override
    public void execute(String arg) {
        try {
            VariableFile.save(VariableFile.path(arg), map_value);
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error: /save: " + e.getMessage());
        }
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: /save <filename>");
    }

    @Override
    public void getShortHelp() {
        System.out.println("/save : saves all variables to a file");
    }
}
