package factory.burger;

public class VegBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Veg Burger created");
    }
}
