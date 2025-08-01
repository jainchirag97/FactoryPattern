package factory.factoryMethod;

import factory.burger.Burger;
import factory.burger.ChickenBurger;
import factory.burger.VegBurger;
import factory.burger.WheatBurger;

interface BurgerFactory {
    Burger createBurger(String type);
}

class BurgerSingh implements BurgerFactory {
    @Override
    public Burger createBurger(String type){
        return switch (type) {
            case "Veg" -> new VegBurger();
            case "Chicken" -> new ChickenBurger();
            default -> null;
        };
    }
}

class BurgerKing implements BurgerFactory {
    @Override
    public Burger createBurger(String type){
        return switch (type) {
            case "Wheat" -> new WheatBurger();
            default -> null;
        };
    }
}

public class FactoryMethodClass {

    public static void main(String[] args) {
        BurgerFactory burgerFactory = new BurgerKing();
        String type = "Wheat";
        Burger burger = burgerFactory.createBurger(type);
        burger.prepare();
    }

}
