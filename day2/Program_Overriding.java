package day2;


class TestA{
	int codeA;
	void print() {
		System.out.println("TestA");
	}
}
class TestB extends TestA{
	int codeB;
	void print() {
		System.out.println("TestB");
	}
}

class TestC extends TestA{
	int codeC;
}

public class Program_Overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TestB obj=new TestB();
		obj.print();

	}

}
