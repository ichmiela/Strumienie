package pl.edu.wszib.java.strumienie.zadanie2;
import java.util.*;
import java.util.stream.*;

public class Zadanie2 {

    public List<String> getExpensiveElectronics(List<Product> products) {
        if (products == null) {
            return List.of();
        }

        return products.stream()
                .filter(Objects::nonNull)
                .filter(p -> p.getCategory() != null
                        && "elektronika".equalsIgnoreCase(p.getCategory().trim()))
                .filter(p -> p.getPrice() > 1000.0)
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .map(Product::getName)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop Dell", "Elektronika", 3500.00),
                new Product("Mysz Logitech", "Elektronika", 150.00),
                new Product("Monitor Samsung", "Elektronika", 1200.00),
                new Product("Klawiatura Razer", "Elektronika", 450.00),
                new Product("Smartfon iPhone", "Elektronika", 4500.00),
                new Product("Krzesło biurowe", "Meble", 800.00),
                new Product("Słuchawki Sony", "Elektronika", 350.00),
                new Product("Tablet Samsung", "Elektronika", 2200.00),
                new Product("Biurko", "Meble", 1500.00),
                new Product("Drukarka HP", "Elektronika", 900.00)
        );

        Zadanie2 zadanie2 = new Zadanie2();
        List<String> result = zadanie2.getExpensiveElectronics(products);
        System.out.println(result);
    }
}



