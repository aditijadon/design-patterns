package factory.abstractFactory.ingredientFactory;

import factory.abstractFactory.cheese.Cheese;
import factory.abstractFactory.cheese.MozzarellaCheese;
import factory.abstractFactory.dough.Dough;
import factory.abstractFactory.dough.ThickCrustDough;
import factory.abstractFactory.sauce.PlumTomatoSauce;
import factory.abstractFactory.sauce.Sauce;
import factory.abstractFactory.veggies.BlackOlives;
import factory.abstractFactory.veggies.Eggplant;
import factory.abstractFactory.veggies.Spinach;
import factory.abstractFactory.veggies.Veggies;

public class ChicagoPizzaIngredientFactory implements PizzaIngredientFactory {
    public Dough createDough() {
        return new ThickCrustDough();
    }

    public Sauce createSauce() {
        return new PlumTomatoSauce();
    }

    public Cheese createCheese() {
        return new MozzarellaCheese();
    }

    public Veggies[] createVeggies() {
        Veggies veggies[] = { new BlackOlives(),
                new Spinach(),
                new Eggplant() };
        return veggies;
    }
}
