public class OrderProcessor {
    public void processOrder(String type) {

        if (type.equals("regular")) {

            System.out.println("Validating order data");
            System.out.println("Calculating total price");
            System.out.println("Processing payment");
            System.out.println("Packing items");
            System.out.println("Shipping with standard delivery");
            System.out.println("Sending confirmation email");
            System.out.println("Saving order to database");

        } else if (type.equals("express")) {

            System.out.println("Validating order data");
            System.out.println("Calculating total price");
            System.out.println("Processing payment");
            System.out.println("Packing items with priority handling");
            System.out.println("Shipping with express delivery");
            System.out.println("Sending confirmation email");
            System.out.println("Saving order to database");

        } else if (type.equals("international")) {

            System.out.println("Validating order data + customs check");
            System.out.println("Calculating total price");
            System.out.println("Processing payment");
            System.out.println("Packing items");
            System.out.println("Shipping with international carrier");
            System.out.println("Sending international confirmation");
            System.out.println("Saving order to database");

        } else {
            System.out.println("Unknown order type");
        }

        System.out.println("==============");
    }
}
