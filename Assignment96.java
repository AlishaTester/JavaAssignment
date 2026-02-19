package assignmentFolder;

public class Assignment96 {
	class MemoryDemo {

	    // -------- Method Area --------
	    // Class information + static variables are stored here
	    static int staticValue = 100;

	    public static void main(String[] args) {

	        // -------- Stack Memory --------
	        int a = 10;           // local variable (stored in stack)
	        int b = 20;           // local variable (stored in stack)

	        // Object reference variable stored in stack
	       // Student s = new Student("Amit");

	        // -------- Heap Memory --------
	        // new Student(...) creates object on Heap
	       // s.display();
	    }
	}

	// Class loaded into Method Area
	class Student {

	    String name; // stored in Heap as part of object

	    Student(String name) {
	        this.name = name;
	    }

	    void display() {   // method bytecode stored in Method Area
	        System.out.println("Name: " + name);
	    }
	}

}
