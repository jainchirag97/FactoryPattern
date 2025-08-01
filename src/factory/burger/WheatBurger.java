package factory.burger;

public class WheatBurger implements Burger {
    @Override
    public void prepare() {
        System.out.println("Wheat Burger created");
    }
}
