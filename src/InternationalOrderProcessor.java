public class InternationalOrderProcessor extends OrderProcessor{
    @Override
    public void shipOrder() {
        System.out.println("Shipping order with international carrier");
    }

    @Override
    public void validateOrder() {
        System.out.println("Validating order data and customs information");
    }

    @Override
    public void sendConfirmation() {
        System.out.println("Sending international shipping confirmation email");
    }
}
