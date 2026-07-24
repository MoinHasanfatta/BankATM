package day6practice;

import java.util.ArrayList;
import java.util.Iterator;

public class StudentDetails {
	public static void main(String[] args) {
		
		Student s1 = new Student(1,"madhu",98);
		Student s2 = new Student(2,"Ajay",76);
		Student s3 = new Student(3,"Zoya",85);
		// creating ArrayList
		ArrayList<Student> details = new ArrayList<>();
		details.add(s1);
		details.add(s2);
		details.add(s3);
		// Getting Iterator
		Iterator<Student> itr = details.iterator();
		// Traversing elements of ArrayList
		while(itr.hasNext()) {
			Student ss = (Student)itr.next();
			System.out.println(ss.rollno + " "+ ss.name + " "+ ss.marks);
		}
	}

}
