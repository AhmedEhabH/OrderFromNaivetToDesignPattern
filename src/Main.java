import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        OrderProcessor op = new OrderProcessor();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Order Type: ");
        String orderType = scanner.nextLine();
        OrderTypes orderTypes = OrderTypes.fromString(orderType);
        op.processOrder(orderType);
    }
}
