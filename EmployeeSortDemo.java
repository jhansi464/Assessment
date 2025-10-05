import java.util.*;
class Employee {
    private int id;
    private String name;
    private double salary;
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public double getSalary() {
        return salary;
    }
    public String toString() {
        return "Employee{" + "id=" + id + ", name='" + name + '\'' + ", salary=" + salary + '}';
    }
}
public class EmployeeSortDemo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Raji", 50000));
        employees.add(new Employee(102, "Hari", 40000));
        employees.add(new Employee(103, "Sivakumari", 60000));
        employees.add(new Employee(104, "Rambabu", 45000));
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Employees sorted by salary (ascending):");
        for (Employee e : employees) {
            System.out.println(e);
        }
        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("\nEmployees sorted by salary (descending):");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}