package me.vyashemang.pizza;

public class VeggieDelight implements BasePizza {

    private static final int COST = 170;

    @Override
    public int cost() {
        return COST;
    }
}
