package factory.garlicBread;

public class ChickenGarlicBread implements GarlicBread {
    @Override
    public void prepare() {
        System.out.println("Chicken Garlic Bread created");
    }
}
