package me.vyashemang.topping;

import me.vyashemang.pizza.BasePizza;

public class Jalapeno extends Toppings {
    private BasePizza basePizza;
    private static final int COST = 50;

    public Jalapeno(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public int cost() {
        return basePizza.cost() + COST;
    }
}
