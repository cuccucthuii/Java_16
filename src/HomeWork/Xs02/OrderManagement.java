package HomeWork.Xs02;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class OrderManagement {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(1, "Nguyen Van A", LocalDate.of(2025, 3, 11), LocalDate.of(2025, 3, 20)),
                new Order(2, "Nguyen Van B", LocalDate.of(2025, 3, 11), null),
                new Order(3, "Nguyen Van C", LocalDate.of(2025, 3, 11), LocalDate.of(2025, 3, 20)),
                new Order(4, "Nguyen Van D", LocalDate.of(2025, 3, 11), null),
                new Order(5, "Nguyen Van E", LocalDate.of(2025, 3, 11), LocalDate.of(2025, 3, 20))
        );

        List<Order> deliveredOrders = orders.stream()
                .filter(order -> order.getDeliveryDate().isPresent())
                .collect(Collectors.toList());
        System.out.println("Các đơn hàng đã giao");
        printOrders(deliveredOrders);

        List<Order> pendingOrders = orders.stream()
                .filter(order -> order.getDeliveryDate().isEmpty())
                .collect(Collectors.toList());
        System.out.println("Các đơn hàng chưa giao");
        printOrders(pendingOrders);

        LocalDate start = LocalDate.of(2025, 3, 17);
        LocalDate end = LocalDate.of(2025, 3, 23);
        long count = orders.stream()
                .filter(order -> order.getDeliveryDate()
                        .map(date -> !date.isBefore(start) && !date.isAfter(end))
                        .orElse(false))
                .count();
        System.out.println("\nSố đơn hàng đã giao từ 2025-03-17 đến 2025-03-23: " + count);
    }

    private static void printOrders(List<Order> orders) {
        orders.forEach(order -> System.out.println(order.toDisplayString()));
    }
}
