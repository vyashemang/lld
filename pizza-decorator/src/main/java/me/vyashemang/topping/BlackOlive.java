package me.vyashemang.topping;

import me.vyashemang.pizza.BasePizza;

public class BlackOlive extends Toppings {
    private BasePizza basePizza;
    private static final int COST = 60;

    public BlackOlive(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + COST;
    }
}
