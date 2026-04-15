public class ExpressOrderProcessor extends OrderProcessor{
    @Override
    public void shipOrder() {
        System.out.println("Shipping order with express delivery");
    }

    @Override
    public void packItems() {
        System.out.println("Packing items with priority handling");
    }
}
