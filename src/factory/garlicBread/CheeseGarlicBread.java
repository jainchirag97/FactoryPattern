package factory.garlicBread;

public class CheeseGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("Cheese Garlic Bread created");
    }
}
