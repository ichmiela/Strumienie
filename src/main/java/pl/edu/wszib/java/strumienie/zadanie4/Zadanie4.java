package pl.edu.wszib.java.strumienie.zadanie4;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Zadanie4 {

    public Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        if (orders == null) {
            return Map.of();
        }

        List<OrderItem> completedItems = orders.stream()
                .filter(Objects::nonNull)
                .filter(o -> "ZREALIZOWANE".equalsIgnoreCase(o.getStatus()))
                .flatMap(order -> order.getItems().stream())
                .filter(Objects::nonNull)
                .toList();

        Map<String, Integer> quantityByProduct = completedItems.stream()
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName,
                        Collectors.summingInt(OrderItem::getQuantity)
                ));

        Map<String, Double> revenueByProduct = completedItems.stream()
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName,
                        Collectors.summingDouble(item -> item.getQuantity() * item.getPrice())
                ));

        Map<String, Map<String, Long>> countsByCategory = completedItems.stream()
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        LinkedHashMap::new,
                        Collectors.groupingBy(
                                OrderItem::getProductName,
                                Collectors.counting()
                        )
                ));

        return countsByCategory.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().entrySet().stream()
                                .map(e -> new ProductStats(e.getKey(), e.getValue()))
                                .sorted((a, b) -> {
                                    int byOrders = Long.compare(b.getOrderCount(), a.getOrderCount());
                                    if (byOrders != 0) return byOrders;

                                    int byQty = Integer.compare(
                                            quantityByProduct.getOrDefault(b.getProductName(), 0),
                                            quantityByProduct.getOrDefault(a.getProductName(), 0)
                                    );
                                    if (byQty != 0) return byQty;

                                    int byRevenue = Double.compare(
                                            revenueByProduct.getOrDefault(b.getProductName(), 0.0),
                                            revenueByProduct.getOrDefault(a.getProductName(), 0.0)
                                    );
                                    if (byRevenue != 0) return byRevenue;

                                    return a.getProductName().compareTo(b.getProductName());
                                })
                                .limit(3)
                                .collect(Collectors.toList()),
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ));
    }

    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
                )),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
                )),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                )),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                ))
        );

        Zadanie4 zadanie4 = new Zadanie4();
        Map<String, List<ProductStats>> result = zadanie4.getTopProductsByCategory(orders);

        String formattedOutput = result.entrySet().stream()
                .map(entry -> {
                    String itemsFormatted = entry.getValue().stream()
                            .map(stat -> "        " + stat)
                            .collect(Collectors.joining(",\n"));
                    return "    \"" + entry.getKey() + "\" = [\n" + itemsFormatted + "\n    ]";
                })
                .collect(Collectors.joining(",\n", "{\n", "\n}"));

        System.out.println(formattedOutput);
    }
}

