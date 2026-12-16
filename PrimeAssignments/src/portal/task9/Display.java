package portal.task9;
//Write a Java program to demonstrate method overloading.

public class Display {

    void show(int id) {
        System.out.println("ID: " + id);
    }

    void show(String name) {
        System.out.println("Name: " + name);
    }

    void show(double salary) {
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Display d = new Display();

        d.show(101);
        d.show("Rahul");
        d.show(25000.50);
    }
}
