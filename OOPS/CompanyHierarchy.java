package OOPS;

// Base Class
class Employee {
    String name;
    String address;
    double salary;
    String jobTitle;

    public Employee(String name, String address, double salary, String jobTitle) {
        this.name = name;
        this.address = address;
        this.salary = salary;
        this.jobTitle = jobTitle;
    }

    public double calculateBonus() {
        return salary * 0.10; // default bonus 10%
    }

    public void generatePerformanceReport() {
        System.out.println("Performance Report:");
        System.out.println("Name: " + name);
        System.out.println("Job Title: " + jobTitle);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("-------------------------------");
    }
}

// Subclass: Manager
class Manager extends Employee {

    public Manager(String name, String address, double salary) {
        super(name, address, salary, "Manager");
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20; // 20% bonus for Managers
    }
}

// Subclass: Developer
class Developer extends Employee {

    public Developer(String name, String address, double salary) {
        super(name, address, salary, "Developer");
    }

    @Override
    public double calculateBonus() {
        return salary * 0.15; // 15% bonus for Developers
    }
}

// Subclass: Programmer
class Programmer extends Employee {

    public Programmer(String name, String address, double salary) {
        super(name, address, salary, "Programmer");
    }

    @Override
    public double calculateBonus() {
        return salary * 0.12; // 12% bonus for Programmers
    }
}

// Main class to test everything
public class CompanyHierarchy {
    public static void main(String[] args) {
        Manager manager = new Manager("Alice", "123 Park St", 80000);
        Developer developer = new Developer("Bob", "456 Lake Rd", 70000);
        Programmer programmer = new Programmer("Charlie", "789 River Ln", 60000);

        manager.generatePerformanceReport();
        developer.generatePerformanceReport();
        programmer.generatePerformanceReport();
    }
}