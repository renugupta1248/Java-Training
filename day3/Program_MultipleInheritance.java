package day3;

interface IUserA{
	int num=10;
	void hello();	
	default void show() {
		System.out.println("Show");
	}
}
interface IUserB{
	int num=20;
	void hello();
	void bye();
	default int show() {
		return 10;
	}
}

class UserC implements IUserA,IUserB{
	public void hello() {
		System.out.println("Hello"+num);
	}
	public void bye() {
		System.out.println("Bye");
	}
}
public class Program_MultipleInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		UserC obj = new UserC();

		obj.hello();
		obj.bye();

	}

}
