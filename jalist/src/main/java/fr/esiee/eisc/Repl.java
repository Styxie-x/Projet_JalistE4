package fr.esiee.eisc;

import fr.esiee.eisc.command.Command;
import fr.esiee.eisc.command.Empty_list;
import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;
import fr.esiee.eisc.metacommand.Help;
import fr.esiee.eisc.metacommand.Metacommand;
import fr.esiee.eisc.metacommand.Quit;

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
    private String tmp = "$tmp";





    public Repl() {
            metacommand.put("/quit", new Quit(this));
            metacommand.put("/help", new Help(metacommand));




            command.put("empty_list", new Empty_list());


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
                print();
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
        if(input.trim().isEmpty()){
            return;
        }

        if(input.trim().startsWith("/")) // meta command
        {
            String[] parts = input.trim().split("\\s+", 2);

            Metacommand mc = metacommand.get(parts[0]);
            if((parts.length == 1)){
                if (mc != null) {
                    mc.execute(null);
                }
            } else {
                if (mc != null) {
                    mc.execute(parts[1]);
                }
            }
        } else if (input.startsWith("$") && input.contains("=")) {
            String[] parts = input.trim().split("\\s+", 3);
            if(parts.length == 3){
                Command cmd = command.get(parts[2]);
                if (cmd != null && !parts[2].isBlank()) {

                    if (parts[0].contains("$")) {
                        Value result = cmd.execute(null, variable);
                        String var = parts[0];
                        setVariable(var, result);
                        System.out.println(var + " = " + getVariable(var));
                    }
                } else{
                    System.out.println("Error : unknown command");
                }
            }else{
                System.out.println("Error: Invalid assignment\n");
            }
        } else{ // command
            String[] parts = input.trim().split("\\s+", 2);
            Command cmd = command.get(parts[0]);

            if (cmd == null) {
                System.out.println("Error: Unknown command");
                return;
            }

            if ((parts.length == 1)) {
                Value result = cmd.execute(null, variable);
                String var = tmp + temporaryVariableCounter;
                temporaryVariableCounter = temporaryVariableCounter + 1;
                setVariable(var, result);
                System.out.println(var + " = " + getVariable(var));
            } else if (parts.length == 2) {
                String var = parts[1];
                Value result =cmd.execute(var, variable);
                setVariable(parts[1], result);
                System.out.println(var + " = " + getVariable(var));
            } else {
                System.out.println("Error : unknown command");
            }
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
