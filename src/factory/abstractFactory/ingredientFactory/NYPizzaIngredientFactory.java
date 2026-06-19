package factory.abstractFactory.ingredientFactory;

import factory.abstractFactory.cheese.Cheese;
import factory.abstractFactory.cheese.ReggianoCheese;
import factory.abstractFactory.dough.Dough;
import factory.abstractFactory.dough.ThinCrustDough;
import factory.abstractFactory.sauce.MarinaraSauce;
import factory.abstractFactory.sauce.Sauce;
import factory.abstractFactory.veggies.*;

public class NYPizzaIngredientFactory implements PizzaIngredientFactory {
    public Dough createDough() {
        return new ThinCrustDough();
    }

    public Sauce createSauce() {
        return new MarinaraSauce();
    }

    public Cheese createCheese() {
        return new ReggianoCheese();
    }

    public Veggies[] createVeggies() {
        Veggies veggies[] = { new Garlic(), new Onion(), new Mushroom(), new RedPepper() };
        return veggies;
    }
}
