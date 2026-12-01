package fr.esiee.eisc.command;
import fr.esiee.eisc.command.Command;
import fr.esiee.eisc.data.ListValue;

public class Empty_list implements Command {


    @Override
    public void execute(String arg) {
        ListValue List = new ListValue(null);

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
