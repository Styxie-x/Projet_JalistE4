package fr.esiee.eisc.data;

public class IntValue implements Value{
    private final int val;


    public IntValue(int val) {
        this.val = val;
    }

    @Override
    public String toString() {
        return "IntValue{" +
                "val=" + val +
                '}';
    }

    public int getVal() {
        return val;
    }


}
