package constructor;

class Student {
	int id;
	String name;

	// Constructor
	Student(int id, String name) {
		this.id = id;
		this.name = name;
	}
}

class StudentCopy {
	int id;
	String name;
	int age;
	int marks;

	// Constructor that copies values from Student object
	StudentCopy(Student s, int age, int marks) {
		this.id = s.id;
		this.name = s.name;
		this.age = age;
		this.marks = marks;

	}

	void display() {
		System.out.println(id + " " + name + " " + age + " " + marks);
	}
}

public class Test {
	public static void main(String[] args) {

		Student s1 = new Student(101, "Ravi");

		// Passing object to another class constructor
		StudentCopy s2 = new StudentCopy(s1, 1, 200);

		s2.display();
	}
}
