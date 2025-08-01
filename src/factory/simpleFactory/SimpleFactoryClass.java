package factory.simpleFactory;

import factory.burger.Burger;
import factory.burger.ChickenBurger;
import factory.burger.VegBurger;
import factory.burger.WheatBurger;

class BurgerFactory{

    public Burger createBurger(String type){
        return switch (type) {
            case "Veg" -> new VegBurger();
            case "Chicken" -> new ChickenBurger();
            case "Wheat" -> new WheatBurger();
            default -> null;
        };
    }
}


public class SimpleFactoryClass {

    public static void main(String[] args){
        String type = "Veg";
        BurgerFactory burgerFactory = new BurgerFactory();
        Burger burger = burgerFactory.createBurger(type);
        burger.prepare();
    }


}
