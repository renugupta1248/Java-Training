package day3;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student_2 {
	int marks;
	String name;
	Student_2(int marks, String name) {
		this.marks = marks;
		this.name = name;
	}
	class StudentComparator implements Comparator<Student_2>{
		
	public int compare(Student_2 obj1,Student_2 obj2) {
		//return obj.marks-this.marks;  // to get the output in asc order return this.marks-obj.marks;
		return obj1.name.compareTo(obj2.name);
		
	}
}

public class Program_Comparator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		Student_2 obj1=new Student_2(90,"A");
		Student_2 obj2=new Student_2(95,"B");
		Student_2 obj3=new Student_2(80,"C");
		List<Student_2>list=new ArrayList<Student_2>();
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		Collections.sort(list,new StudentComparator());
		for(Student_2 obj:list) {
			System.out.println(obj.marks+":"+obj.name);
		}

	}

}

