package portal.task9;
//Write a Java program to demonstrate a method that accepts parameters.

public class Employee {

    void display(String name, int salary) {

        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee e = new Employee();

        e.display("Amit", 25000);
    }
}
