package strategy.quack;

public class Mute implements QuackBehavior {
    public void quack() {
        System.out.println("<<Silence>>");
    }
}
