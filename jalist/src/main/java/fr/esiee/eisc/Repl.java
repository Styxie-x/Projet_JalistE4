package fr.esiee.eisc;

import fr.esiee.eisc.command.Append;
import fr.esiee.eisc.command.Command;
import fr.esiee.eisc.command.Concat;
import fr.esiee.eisc.command.Empty_list;
import fr.esiee.eisc.command.Find;
import fr.esiee.eisc.command.Intersect;
import fr.esiee.eisc.command.Lcp;
import fr.esiee.eisc.command.Len;
import fr.esiee.eisc.command.Repeat;
import fr.esiee.eisc.command.Rotate;
import fr.esiee.eisc.command.Shuffle;
import fr.esiee.eisc.command.Sort;
import fr.esiee.eisc.command.Sub;
import fr.esiee.eisc.command.Swap;
import fr.esiee.eisc.command.Uniq;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.metacommand.Help;
import fr.esiee.eisc.metacommand.Load;
import fr.esiee.eisc.metacommand.Metacommand;
import fr.esiee.eisc.metacommand.Quit;
import fr.esiee.eisc.metacommand.Save;
import fr.esiee.eisc.metacommand.Vars;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Repl {
    private boolean shell_status = false;
    private String input;
    private Scanner scanner;
    private final Map<String, Metacommand> metacommand = new HashMap<>();
    private final Map<String, Value> variable = new HashMap<>();
    private final Map<String, Command> command = new HashMap<>();
    private int temporaryVariableCounter = 0;
    private final static String tmp = "$tmp";



    public Repl() {
        metacommand.put("/quit", new Quit(this));
        metacommand.put("/help", new Help(metacommand, command));
        metacommand.put("/vars", new Vars(variable));
        metacommand.put("/save", new Save(variable));
        metacommand.put("/load", new Load(variable));

        command.put("empty_list", new Empty_list());
        command.put("len", new Len());
        command.put("append", new Append());
        command.put("concat", new Concat());
        command.put("sort", new Sort());
        command.put("shuffle", new Shuffle());
        command.put("repeat", new Repeat());
        command.put("swap", new Swap());
        command.put("sub", new Sub());
        command.put("rotate", new Rotate());
        command.put("find", new Find());
        command.put("uniq", new Uniq());
        command.put("lcp", new Lcp());
        command.put("intersect", new Intersect());
    }

    public void start(){
        shell_status = true;
        System.out.println("==========================================");
        System.out.println("   JaList REPL v1.0 - List & String Shell ");
        System.out.println("   Commands: /help  |  Exit: /quit        ");
        System.out.println("==========================================");

        //-------------------- all test code here -------------------

        //-------------------- all test code here -------------------

        scanner = new Scanner(System.in);
        while(shell_status){
            if (read()) {
                evaluate(input);
            }
        }
    }

    public boolean read(){
        System.out.print(">");
        if(scanner.hasNextLine()) {
            input = scanner.nextLine();
            return true;
        }else{
            end();
            return false;
        }
    }


    public void evaluate(String input) {
        input = input.trim();

        if (input.isEmpty()) {
            return;
        }

        // 1. META-COMMANDS
        if (input.startsWith("/")) {
            String[] parts = input.split("\\s+", 2);
            Metacommand mc = metacommand.get(parts[0]);
            if (mc == null) {
                System.out.println("Error: Unknown metacommand");
                return;
            }
            String arguments = parts.length == 2 ? parts[1] : null;
            mc.execute(arguments);
            return;
        }

        // 2. ASSIGNMENT
        String targetVariable = null;
        String commandExpression = input;
        int equals = input.indexOf('=');
        int quote = input.indexOf('"');
        if (equals >= 0 && (quote < 0 || equals < quote)) {
            String[] assignment = input.split("=", 2);
            targetVariable = assignment[0].trim();
            commandExpression = assignment[1].trim();
            if (!targetVariable.startsWith("$") || targetVariable.length() == 1
                    || targetVariable.chars().anyMatch(Character::isWhitespace) || commandExpression.isEmpty()) {
                System.out.println("Error: Invalid assignment");
                return;
            }
        }

        // 3. COMMAND NAME AND ARGUMENTS
        String[] parts = commandExpression.split("\\s+", 2);
        String commandName = parts[0];
        String arguments = parts.length == 2 ? parts[1] : null;

        // 4. FIND COMMAND
        Command cmd = command.get(commandName);
        if (cmd == null) {
            System.out.println("Error: Unknown command");
            return;
        }

        // 5. EXECUTE COMMAND AND STORE RESULT
        try {
            Value result = cmd.execute(arguments, variable);
            if (targetVariable == null) {
                do {
                    targetVariable = tmp + temporaryVariableCounter;
                    temporaryVariableCounter++;
                } while (variable.containsKey(targetVariable));
            }
            setVariable(targetVariable, result);
            System.out.println(targetVariable + " = " + getVariable(targetVariable));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }





    public void print(){
        System.out.println();
    }

    public void end(){
        scanner.close();
        shell_status = false;

    }




    public void setVariable(String name, Value value) {
        if (variable.containsKey(name)) {
            Value oldValue = variable.get(name);
            if (oldValue.getClass() != value.getClass()) {
                throw new IllegalArgumentException("Variable type mismatch");
            }
        }
        variable.put(name, value);
    }

    public Value getVariable(String name){
        if(name.isBlank()){
            throw new IllegalArgumentException("name error");
        }
        if(variable.containsKey(name)){
            return variable.get(name);
        } else{
            throw new IllegalArgumentException("unknown variable");
        }

    }
    public void removeVariable(String name){
        if(name.isBlank()){
            throw new IllegalArgumentException("name error");
        }
        if(variable.containsKey(name)){
            variable.remove(name);
        } else{
            throw new IllegalArgumentException("unknown variable");
        }

    }

}
