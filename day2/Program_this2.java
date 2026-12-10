package day2;

class TestD{
	int code;
	String testName;
	TestD(){
		this(102,"MathsTest");
		System.out.println("Default Constructor");
	}
	TestD(int code,String testName){
		System.out.println("Parameterized Constructor");
	}
	void setCode(int code) {
		//this() //this with () cant be used in any method this could be used with constructors only.
		this.code=code;
	}
}

public class Program_this2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestK obj=new TestK();
		System.out.println(obj.code+":"+obj.testName);

	}

}
