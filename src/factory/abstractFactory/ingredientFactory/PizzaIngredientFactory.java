package factory.abstractFactory.ingredientFactory;

import factory.abstractFactory.cheese.Cheese;
import factory.abstractFactory.dough.Dough;
import factory.abstractFactory.sauce.Sauce;
import factory.abstractFactory.veggies.Veggies;

public interface PizzaIngredientFactory {
    Dough createDough();
    Sauce createSauce();
    Cheese createCheese();
    Veggies[] createVeggies();
}
