package strategy;

import strategy.fly.FlyBehavior;
import strategy.fly.FlyNoWay;
import strategy.quack.Quack;
import strategy.quack.QuackBehavior;

public class ModelDuck extends Duck{
    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    public ModelDuck(FlyBehavior fb, QuackBehavior qb) {
        flyBehavior = fb;
        quackBehavior = qb;
    }

    public void display() {
        System.out.println(("I'm a model duck"));
    }
}
