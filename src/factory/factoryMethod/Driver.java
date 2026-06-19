package factory.factoryMethod;

import factory.factoryMethod.pizza.Pizza;
import factory.factoryMethod.pizzaStore.ChicagoPizzaStore;
import factory.factoryMethod.pizzaStore.NYPizzaStore;
import factory.factoryMethod.pizzaStore.PizzaStore;

public class Driver {
    static void main(String[] args) {
        PizzaStore nyStore = new NYPizzaStore();
        PizzaStore chicagoStore = new ChicagoPizzaStore();

        Pizza pizza = nyStore.orderPizza("cheese");
        System.out.println("Ethan ordered a " + pizza.getName() + "\n");

        pizza = chicagoStore.orderPizza("cheese");
        System.out.println("Joel ordered a " + pizza.getName() + "\n");

        pizza = nyStore.orderPizza("veggie");
        System.out.println("Ethan ordered a " + pizza.getName() + "\n");

        pizza = chicagoStore.orderPizza("veggie");
        System.out.println("Joel ordered a " + pizza.getName() + "\n");
    }
}
