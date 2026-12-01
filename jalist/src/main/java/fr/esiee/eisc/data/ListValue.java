package fr.esiee.eisc.data;

import java.util.List;

public class ListValue implements Value{
    private final List<String> val;

    public ListValue(List<String> val) {
        this.val = List.copyOf(val);
    }

    @Override
    public String toString() {
        return "ListValue{" +
                "val=" + val +
                '}';
    }

    public List<String> getVal() {
        return val;
    }
}
