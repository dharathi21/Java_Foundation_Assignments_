
import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.time.LocalDate;

public class OrderApp {

    static List<Order> orders = new ArrayList<>();
    static Predicate<Order> validAmount =
            order -> order.getAmount() > 0;
    static Predicate<Order> validPincode =
            order -> order.getPincode() != null
                    && order.getPincode().matches("\\d{6}");
    static Predicate<Order> stockAvailable =
            order -> order.isStockAvailable();

    static Predicate<Order> couponNotExpired =
            order -> order.getCouponExpiry() != null
                    && !order.getCouponExpiry()
                    .isBefore(LocalDate.now());

    static Predicate<Order> allowedPayment =
            order -> order.getPaymentMode() != null
                    && Arrays.asList("UPI", "CARD", "COD")
                    .contains(order.getPaymentMode());


    static Predicate<Order> allRules =
            validAmount
                    .and(validPincode)
                    .and(stockAvailable)
                    .and(couponNotExpired)
                    .and(allowedPayment);


    public static Optional<Order> findOrderById(int id) {

        return orders.stream()
                .filter(order -> order.getOrderId() == id)
                .findFirst();
    }

    public static void main(String[] args) {

        LocalDate today = LocalDate.now();


        orders.add(new Order(101, 1000, "641001",
                true, today.plusDays(5), "UPI", 0.18));

        orders.add(new Order(102, 0, "641002",
                true, today.plusDays(5), "CARD", 0.18));

        orders.add(new Order(103, 2000, "641003",
                true, today, "CARD", 0.18));

        orders.add(new Order(104, 1500, "ABC123",
                true, today.plusDays(5), "UPI", 0.18));

        orders.add(new Order(105, 500, "641005",
                false, today.plusDays(5), "COD", 0.18));

        orders.add(new Order(106, 3000, "641006",
                true, today.plusDays(10), "UPI", 0.18));

        List<Order> validOrders = orders.stream()
                .filter(allRules)
                .collect(Collectors.toList());

        System.out.println("VALID ORDERS:");

        validOrders.forEach(order ->
                System.out.println(order.getOrderId())
        );

        Function<Order, Double> getAmount =
                order -> order.getAmount();


        BiFunction<Double, Double, Double> calculateTax =
                (amount, rate) -> amount * rate;

        UnaryOperator<Double> roundAmount =
                amount -> Math.round(amount * 100.0) / 100.0;


        System.out.println("\nPAYMENT DETAILS:");

        validOrders.forEach(order -> {

            double amount = getAmount.apply(order);

            double tax = roundAmount.apply(
                    calculateTax.apply(
                            amount, order.getTaxRate()
                    )
            );

            double payable = roundAmount.apply(amount + tax);

            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Amount: " + amount);
            System.out.println("Tax: " + tax);
            System.out.println("Payable: " + payable);
            System.out.println("----------------");
        });

        double orderAmount = findOrderById(101)
                .map(Order::getAmount)
                .orElse(0.0);

        System.out.println("\nOrder amount: " + orderAmount);

        Order foundOrder = findOrderById(103)
                .orElseThrow(
                        () -> new RuntimeException("Order not found")
                );

        System.out.println("Found order: "
                + foundOrder.getOrderId());

        List<Order> invalidAmountOrders = orders.stream()
                .filter(validAmount.negate())
                .collect(Collectors.toList());

        System.out.println("Invalid amount orders: "
                + invalidAmountOrders.size());

        Predicate<Order> amountOrStock =
                validAmount.or(stockAvailable);

        System.out.println("Amount or stock valid: "
                + amountOrStock.test(orders.get(0)));

        int discount = 100;

        Runnable confirmation = () ->
                System.out.println(
                        "Order confirmed. Discount: " + discount
                );

        confirmation.run();
    }
}
