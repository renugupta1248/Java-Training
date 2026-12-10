package day3;

interface ITest{
	final static public int num=10; //by default public static and final
	void hello(); //by default public and abstract
	public abstract void bye(); //public abstract
	default void printData() {
		System.out.println("Hello All");
	}
	static void showData() {
		System.out.println("Show All");
	}
}

class Test implements ITest{
    public void hello() {
		System.out.println("Hello");
	}
	public void bye() {
		System.out.println("Bye");		
	}
}

public class Program_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Test obj = new Test();
		obj.hello();
		obj.bye();

		//ITest obj=new ITest();
		//ITest.num=20;
		
	}

}
