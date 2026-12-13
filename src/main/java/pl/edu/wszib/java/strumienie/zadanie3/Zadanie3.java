package pl.edu.wszib.java.strumienie.zadanie3;

import java.util.*;
import java.util.stream.*;

public class Zadanie3 {

    public Map<String, Double> getHighPayingDepartments(List<Employee> employees) {
        if (employees == null) {
            return Map.of();
        }

        return employees.stream()
                .filter(Objects::nonNull)
                .filter(e -> e.getDepartment() != null)
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 5000.0)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> Math.round(entry.getValue() * 100.0) / 100.0
                ));
    }

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Anna Kowalska", "IT", 8000.00),
                new Employee("Jan Nowak", "IT", 7500.00),
                new Employee("Maria Wiśniewska", "HR", 4500.00),
                new Employee("Piotr Zieliński", "IT", 9000.00),
                new Employee("Katarzyna Lewandowska", "HR", 4800.00),
                new Employee("Tomasz Kamiński", "Sprzedaż", 5500.00),
                new Employee("Agnieszka Wójcik", "Sprzedaż", 6000.00),
                new Employee("Michał Kowalczyk", "IT", 8500.00),
                new Employee("Ewa Szymańska", "HR", 5000.00),
                new Employee("Paweł Dąbrowski", "Sprzedaż", 5800.00),
                new Employee("Magdalena Król", "Marketing", 6500.00),
                new Employee("Krzysztof Piotrowski", "Marketing", 7000.00),
                new Employee("Joanna Grabowska", "HR", 4200.00),
                new Employee("Adam Pawlak", "Sprzedaż", 6200.00)
        );

        Zadanie3 zadanie3 = new Zadanie3();

        Map<String, Double> result = zadanie3.getHighPayingDepartments(employees);

        String formattedOutput = result.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> String.format(Locale.US, "    \"%s\" = %.2f",
                        entry.getKey(), entry.getValue()))
                .collect(Collectors.joining(",\n", "{\n", "\n}"));

        System.out.println(formattedOutput);
    }
}




