package me.vyashemang;

import me.vyashemang.pizza.BasePizza;
import me.vyashemang.pizza.Margherita;
import me.vyashemang.pizza.VeggieDelight;
import me.vyashemang.topping.BlackOlive;
import me.vyashemang.topping.ExtraCheese;
import me.vyashemang.topping.Jalapeno;
import me.vyashemang.topping.Toppings;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        BasePizza preparedPizza1 = new ExtraCheese(new BlackOlive(new Margherita()));
        System.out.println(preparedPizza1.cost());

        BasePizza preparedPizza2 = new Jalapeno(new ExtraCheese(new VeggieDelight()));
        System.out.println(preparedPizza2.cost());
    }
}
