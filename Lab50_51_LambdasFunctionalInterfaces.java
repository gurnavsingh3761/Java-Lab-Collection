package labs;

import java.util.*;
import java.util.function.*;

public class Lab50_51_LambdasFunctionalInterfaces {
    static class Employee {
        String name; String department; double salary;
        Employee(String n, String d, double s) { name=n; department=d; salary=s; }
        public String toString() { return name + " (" + department + "): " + salary; }
    }
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee("Asha","IT",65000),
                new Employee("Ravi","Sales",48000),
                new Employee("Meena","IT",72000)));

        employees.sort((a,b) -> Double.compare(a.salary,b.salary)); // anonymous-style comparator replaced
        System.out.println("Sorted using lambda: " + employees);

        Predicate<Employee> highSalary = e -> e.salary >= 60000;
        Function<Employee,String> label = e -> e.name + " - " + e.department;
        Consumer<Employee> printer = System.out::println;
        Supplier<Employee> newEmployee = () -> new Employee("New Hire","HR",40000);

        employees.stream().filter(highSalary).map(label).forEach(System.out::println);
        employees.forEach(printer);
        System.out.println("Supplier: " + newEmployee.get());

        employees.forEach(Lab50_51_LambdasFunctionalInterfaces::printEmployee);
    }
    private static void printEmployee(Employee e) { System.out.println("Method reference: " + e.name); }
}
