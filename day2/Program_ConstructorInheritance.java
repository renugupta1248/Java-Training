package day2;

class Parent{
	
	String house;
	Parent(){
		System.out.println("Parent Constructor Called");
	}
	
}

class Child extends Parent{
	
	String car;
	Child(){
		System.out.println("Child Constructor Called");
	}
	
}

public class Program_ConstructorInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Child c1=new Child();
		c1.house="3Bhk";
		c1.car="KIA";
		System.out.println(c1.house+" : "+c1.car);

	}

}
