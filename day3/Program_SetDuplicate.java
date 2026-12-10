package day3;

import java.util.HashSet;
import java.util.Set;

class Student3
{
	int rollNo;
	String name;
	Student3(int rollNo, String name){
		this.rollNo=rollNo;
		this.name=name;
	}
}

public class Program_SetDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Student3>set=new HashSet<Student3>();
		Student3 obj1=new Student3(1,"A");
		Student3 obj2=new Student3(1,"B");
		set.add(obj1);
		set.add(obj2);
		
		for (Student3 obj:set) {
			System.out.println(obj.rollNo+":"+obj.name);
		}

	}

}
