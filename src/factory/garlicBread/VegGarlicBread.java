package factory.garlicBread;

public class VegGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("Veg Garlic Bread created");
    }
}
