package day2;

final class TestK{
	String testName="Maths Test";
	final int code=10;
	final String schoolName="ABC Public School";
	void setCode(int code1) {
		code=102;  
		testName="Science Test";
	}
	final void print() {
		System.out.println("Hello");
	}
	void print(int num) {
		
	}
}
class TestM extends TestK{
	void print (int num) {
		
	}
	void print() {
		System.out.println("Bye");
	}
}
public class Program_Final {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestK obj=new TestK();
		System.out.println(obj.code);
		obj.code=182;

	}

}
