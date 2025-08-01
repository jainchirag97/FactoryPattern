package factory.abstractFactory;

import factory.burger.Burger;
import factory.burger.ChickenBurger;
import factory.burger.VegBurger;
import factory.burger.WheatBurger;
import factory.garlicBread.CheeseGarlicBread;
import factory.garlicBread.ChickenGarlicBread;
import factory.garlicBread.GarlicBread;
import factory.garlicBread.VegGarlicBread;

interface BurgerFactory {
    Burger createBurger(String type);
    GarlicBread createGarlicBread(String type);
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

    @Override
    public GarlicBread createGarlicBread(String type) {
        return switch (type) {
            case "Veg" -> new VegGarlicBread();
            case "Chicken" -> new ChickenGarlicBread();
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

    @Override
    public GarlicBread createGarlicBread(String type) {
        return switch (type) {
            case "Cheese" -> new CheeseGarlicBread();
            default -> null;
        };
    }
}

public class AbstractFactoryClass {

    public static void main(String[] args) {
        BurgerFactory burgerFactory = new BurgerKing();
        String burgerType = "Wheat";
        String garlicType = "Cheese";

        Burger burger = burgerFactory.createBurger(burgerType);
        GarlicBread garlicBread = burgerFactory.createGarlicBread(garlicType);

        burger.prepare();
        garlicBread.prepare();
    }
}
