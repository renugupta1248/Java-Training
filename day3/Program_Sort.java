package day3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student_1 implements Comparable<Student_1>{
	int marks;
	String name;
	public Student_1(int marks, String name) {
		this.marks = marks;
		this.name = name;
	}
	public int compareTo(Student_1 obj) {
		//return obj.marks-this.marks;  // to get the output in asc order return this.marks-obj.marks;
		return obj.name.compareTo(this.name);
		
	}
}

public class Program_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student_1 obj1=new Student_1(90,"A");
		Student_1 obj2=new Student_1(95,"B");
		Student_1 obj3=new Student_1(80,"C");
		List<Student_1>list=new ArrayList<Student_1>();
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		Collections.sort(list);
		for(Student_1 obj:list) {
			System.out.println(obj.marks+":"+obj.name);
		}



	}

}
