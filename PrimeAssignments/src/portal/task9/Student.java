package portal.task9;
//Write a Java program to demonstrate instance methods inside a class.

class Student {

    void display() {
        System.out.println("Hello Student");
    }

    public static void main(String[] args) {

        Student s = new Student();
        s.display();
    }
}
