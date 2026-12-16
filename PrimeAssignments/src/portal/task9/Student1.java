package portal.task9;
//Write a Java program to pass an object as an argument to a method.

public class Student1 {

    int id;
    String name;

    void display(Student1 s) {

        System.out.println("ID: " + s.id);
        System.out.println("Name: " + s.name);
    }

    public static void main(String[] args) {

        Student1 s1 = new Student1();

        s1.id = 101;
        s1.name = "Rahul";

        s1.display(s1);
    }
}
