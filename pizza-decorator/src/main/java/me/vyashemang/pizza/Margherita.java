package me.vyashemang.pizza;

public class Margherita implements BasePizza {

    private static final int COST = 150;

    @Override
    public int cost() {
        return COST;
    }
}
