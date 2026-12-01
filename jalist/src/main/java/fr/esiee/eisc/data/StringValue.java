package fr.esiee.eisc.data;

public class StringValue implements Value{
    private final String val;


    public StringValue(String val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return "StringValue{" +
                "val='" + val + '\'' +
                '}';
    }

    public String getVal() {
        return val;
    }
}
