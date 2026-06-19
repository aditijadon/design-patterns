package factory.factoryMethod.pizzaStore;

import factory.factoryMethod.pizza.ChicagoStyleCheesePizza;
import factory.factoryMethod.pizza.ChicagoStyleVeggiePizza;
import factory.factoryMethod.pizza.Pizza;

public class ChicagoPizzaStore extends PizzaStore {
    Pizza createPizza(String item) {
        if (item.equals("cheese")) {
            return new ChicagoStyleCheesePizza();
        } else if (item.equals("veggie")) {
            return new ChicagoStyleVeggiePizza();
        } else return null;
    }
}
