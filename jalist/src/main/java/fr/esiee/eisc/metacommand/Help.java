
package fr.esiee.eisc.metacommand;

import fr.esiee.eisc.command.Command;

import java.util.Map;

public class Help implements Metacommand {

    private final Map<String, Metacommand> mc;
    private final Map<String, Command> cmd;

    public Help(Map<String, Metacommand> arg_mc, Map<String, Command> arg_cmd) {
        mc = arg_mc;
        cmd = arg_cmd;
    }

    @Override
    public void execute(String arg) {
        if (arg == null || arg.isBlank()) {
            // Display all metacommands
            for (Metacommand e : mc.values()) {
                e.getShortHelp();
            }
            // Display all commands
            for (Command e : cmd.values()) {
                e.getShortHelp();
            }
        } else {
            arg = arg.trim();
            // Search in commands
            Command command = cmd.get(arg);
            if (command != null) {
                command.getDetailedHelp();
                return;
            }
            // Search in metacommands
            Metacommand metacommand = mc.get(arg);
            if (metacommand != null) {
                metacommand.getDetailedHelp();
                return;
            }
            System.out.println("Unknown command: " + arg);
        }
    }

    @Override
    public void getDetailedHelp() {
        getShortHelp();
        System.out.println("Usage: /help <command>");
        System.out.println("Displays detailed help for a command or metacommand.");
    }

    @Override
    public void getShortHelp() {
        System.out.println("/help : displays available commands and metacommands");
    }
}
