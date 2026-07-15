package me.vyashemang.topping;

import me.vyashemang.pizza.BasePizza;

public class ExtraCheese extends Toppings {
    private static final int COST = 70;

    BasePizza basePizza;

    public ExtraCheese(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + COST;
    }
}
