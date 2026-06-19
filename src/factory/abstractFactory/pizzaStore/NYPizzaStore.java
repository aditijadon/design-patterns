package factory.abstractFactory.pizzaStore;

import factory.abstractFactory.ingredientFactory.NYPizzaIngredientFactory;
import factory.abstractFactory.ingredientFactory.PizzaIngredientFactory;
import factory.abstractFactory.pizza.CheesePizza;
import factory.abstractFactory.pizza.Pizza;
import factory.abstractFactory.pizza.VeggiePizza;

public class NYPizzaStore extends PizzaStore {
    protected Pizza createPizza(String item) {
        Pizza pizza = null;
        PizzaIngredientFactory ingredientFactory = new NYPizzaIngredientFactory();
        if (item.equals("cheese")) {
            pizza = new CheesePizza(ingredientFactory);
            pizza.setName("New York Style Cheese Pizza");
        }
        else if (item.equals("veggie")) {
            pizza = new VeggiePizza(ingredientFactory);
            pizza.setName("New York Style Veggie Pizza");
        }
        return pizza;
    }
}
