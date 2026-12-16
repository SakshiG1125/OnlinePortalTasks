package portal.task9;
//Write a Java program to demonstrate the use of the this keyword.

public class Empthis {


	    int id;
	    String name;

	    void setDetails(int id, String name) {

	        this.id = id;
	        this.name = name;
	    }

	    void display() {

	        System.out.println("ID: " + id);
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args) {

	    	Empthis e = new Empthis();

	        e.setDetails(101, "Rahul");

	        e.display();
	    }
	}

