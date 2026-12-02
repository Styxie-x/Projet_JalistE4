package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;

import java.util.Map;

public interface Command {
    Value execute(String arg, Map<String, Value> value);
    void getDetailedHelp();
    void getShortHelp();

}


