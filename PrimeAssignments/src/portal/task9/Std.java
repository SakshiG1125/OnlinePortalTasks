package portal.task9;
//Write a Java program to demonstrate multiple objects of the same class.

public class Std {
	

	    int id;
	    String name;

	    void display() {

	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args) {

	    	Std s1 = new Std();
	    	Std s2 = new Std();

	        s1.id = 101;
	        s1.name = "Rahul";

	        s2.id = 102;
	        s2.name = "Amit";

	        s1.display();
	        s2.display();
	    }
	}


