package fr.esiee.eisc.command;

import fr.esiee.eisc.data.Value;

public interface Command {
    Value execute(String arg);
    void getDetailedHelp();
    void getShortHelp();

}


