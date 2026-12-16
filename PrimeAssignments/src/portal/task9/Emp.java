package portal.task9;
//Write a Java program to return an object from a method.
public class Emp {

	    int id;
	    String name;

	    Emp getEmployee() {

	        Emp e = new Emp();

	        e.id = 101;
	        e.name = "Amit";

	        return e;
	    }

	    public static void main(String[] args) {

	        Emp obj = new Emp();

	        Emp e1 = obj.getEmployee();

	        System.out.println("ID: " + e1.id);
	        System.out.println("Name: " + e1.name);
	    }
	}

