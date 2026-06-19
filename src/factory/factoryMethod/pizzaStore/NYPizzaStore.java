package factory.factoryMethod.pizzaStore;

import factory.factoryMethod.pizza.NYStyleCheesePizza;
import factory.factoryMethod.pizza.NYStyleVeggiePizza;
import factory.factoryMethod.pizza.Pizza;

public class NYPizzaStore extends PizzaStore {
    Pizza createPizza(String item) {
        Pizza pizza = null;
        if (item.equals("cheese")) {
            pizza = new NYStyleCheesePizza();
        }
        else if (item.equals("veggie")) {
            pizza = new NYStyleVeggiePizza();
        }
        return pizza;
    }
}
