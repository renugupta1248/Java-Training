package day3;

 class Parent{
	String house;
	static void print() {
		System.out.println("Parent");
	}
}

class Child extends Parent{
	String car;
	static void print() {
		System.out.println("Child");
	}
}

public class Program_Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
Parent p=new Parent(); //we can not create object of abstract class
		
Parent c=new Child();//if we want to use properties of Parent class only we will user this way bcz this is faster
c.print();  //Dynamic Polymorphism
//here parent class properties should be called but still method overriding is happening this is called Dynamic Polymorphism 

Child c1=new Child();//if we want to use properties of Parent and child both we can use this way but this is slower

	}

}
