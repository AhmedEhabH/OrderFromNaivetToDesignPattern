public abstract class OrderProcessor {

    public final void processOrder() {
        validateOrder();
        calculateTotal();
        processPayment();
        packItems();
        shipOrder();
        sendConfirmation();
        saveOrder();
        System.out.println("==============");
    }

    public void validateOrder() {
        System.out.println("Validating order data");
    }

    public void calculateTotal() {
        System.out.println("Calculating total price");
    }

    public void processPayment() {
        System.out.println("Processing payment");
    }

    public void packItems() {
        System.out.println("Packing items");
    }

    public abstract void shipOrder();

    public void sendConfirmation() {
        System.out.println("Sending confirmation email");
    }

    public void saveOrder() {
        System.out.println("Saving order to database");
    }
}
