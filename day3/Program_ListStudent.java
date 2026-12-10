package day3;
import java.util.ArrayList;
import java.util.List;

 class Student {
	
	int rollno;
	String name;
	Student(int rollno,String name){
		this.rollno=rollno;
		this.name=name;
	}
	
 }
 public class Program_ListStudent{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		ArrayList<Student>list=new ArrayList<Student>();
	    Student s1=new Student(101,"Rajat");
	    Student s2=new Student(102,"Rohan");
	    Student s3=new Student(103,"Shreya");
	    
	    list.add(s1);
	    list.add(s2);
	    list.add(s3);
	    
	    for (Student s: list) {
	    	System.out.println(s.rollno+":"+s.name);
	}

}
}